// Experiment 4: Secure File Sharing Simulation with CloudSim
// NOTE: Requires CloudSim library added to project.
package org.cloudsim.securefilesharing;

import java.util.*;
import org.cloudbus.cloudsim.*;
import org.cloudbus.cloudsim.core.CloudSim;
import org.cloudbus.cloudsim.provisioners.*;

public class SecureFileSharingSimulation {
    public static void main(String[] args) {
        try {
            CloudSim.init(1, Calendar.getInstance(), false);
            Datacenter datacenter = createDatacenter("Secure_Datacenter");
            DatacenterBroker broker = new DatacenterBroker("Secure_Broker");
            int brokerId = broker.getId();

            // Secure VM
            Vm secureVm = new Vm(0, brokerId, 1000, 1, 2048, 1000, 10000, "Xen", new CloudletSchedulerTimeShared());
            broker.submitVmList(Arrays.asList(secureVm));

            // Secure File (Cloudlet)
            List<Cloudlet> cloudletList = new ArrayList<>();
            UtilizationModel model = new UtilizationModelFull();
            Cloudlet secureFile = new Cloudlet(0, 3000, 1, 300, 300, model, model, model);
            secureFile.setUserId(brokerId);
            cloudletList.add(secureFile);
            broker.submitCloudletList(cloudletList);

            CloudSim.startSimulation();
            CloudSim.stopSimulation();
            printSecureLog(broker.getCloudletReceivedList());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // Datacenter Creation
    private static Datacenter createDatacenter(String name) {
        List<Host> hostList = new ArrayList<>();
        List<Pe> peList = new ArrayList<>();
        peList.add(new Pe(0, new PeProvisionerSimple(1000)));
        Host host = new Host(0, new RamProvisionerSimple(8192), new BwProvisionerSimple(10000), 1000000, peList, new VmSchedulerTimeShared(peList));
        hostList.add(host);
        DatacenterCharacteristics characteristics = new DatacenterCharacteristics("x86", "Linux", "Xen", hostList, 10.0, 3.0, 0.05, 0.001, 0.0);
        try {
            return new Datacenter(name, characteristics, new VmAllocationPolicySimple(hostList), new LinkedList<Storage>(), 0);
        } catch (Exception e) {
            return null;
        }
    }
    // Secure Log Output
    private static void printSecureLog(List<Cloudlet> list) {
        System.out.println("\n====== SECURE FILE SHARING LOG ======");
        System.out.println("FileID\tSTATUS\tVM\tACCESS");
        for (Cloudlet c : list) {
            System.out.println(c.getCloudletId() + "\t" + c.getStatus() + "\t" + c.getVmId() + "\tAuthorized Access");
        }
    }
}
