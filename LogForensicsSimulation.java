// Experiment 3: CloudSim Log Forensics Simulation
// NOTE: Requires CloudSim library added to project.
package org.cloudsim.logforensics;

import java.util.*;
import org.cloudbus.cloudsim.*;
import org.cloudbus.cloudsim.core.CloudSim;
import org.cloudbus.cloudsim.provisioners.*;

public class LogForensicsSimulation {
    public static void main(String[] args) {
        try {
            CloudSim.init(1, Calendar.getInstance(), false);
            Datacenter datacenter = createDatacenter("Forensic_Datacenter");
            DatacenterBroker broker = new DatacenterBroker("Forensic_Broker");
            int brokerId = broker.getId();

            // Create VM
            Vm vm = new Vm(0, brokerId, 1000, 1, 2048, 1000, 10000, "Xen", new CloudletSchedulerTimeShared());
            broker.submitVmList(Arrays.asList(vm));

            // Create Cloudlets (Log Sources)
            List<Cloudlet> cloudletList = new ArrayList<>();
            UtilizationModel model = new UtilizationModelFull();
            for (int i = 0; i < 5; i++) {
                Cloudlet cloudlet = new Cloudlet(i, (i + 1) * 2000, 1, 300, 300, model, model, model);
                cloudlet.setUserId(brokerId);
                cloudletList.add(cloudlet);
            }
            broker.submitCloudletList(cloudletList);

            CloudSim.startSimulation();
            CloudSim.stopSimulation();
            performLogForensics(broker.getCloudletReceivedList());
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

    // Log Forensics Function
    private static void performLogForensics(List<Cloudlet> logs) {
        System.out.println("\n=========== LOG FORENSICS REPORT ===========");
        System.out.println("ID\tSTATUS\tEXEC_TIME\tANALYSIS");
        double threshold = 5.0;
        for (Cloudlet c : logs) {
            double execTime = c.getFinishTime() - c.getExecStartTime();
            String analysis = (execTime > threshold) ? "⚠ Suspicious Delay Detected" : "Normal Execution";
            System.out.println(c.getCloudletId() + "\t" + c.getStatus() + "\t" + execTime + "\t\t" + analysis);
        }
    }
}
