// Experiment 2: Resource Management Simulation with CloudSim
// NOTE: This code requires CloudSim 3.0.3 or compatible library
package org.cloudsim.resource;

import java.util.*;
import org.cloudbus.cloudsim.*;
import org.cloudbus.cloudsim.core.CloudSim;
import org.cloudbus.cloudsim.provisioners.*;

public class ResourceManagementSimulation {
    public static void main(String[] args) {
        try {
            // Step 1: Initialize CloudSim
            int numUsers = 1;
            Calendar calendar = Calendar.getInstance();
            boolean traceFlag = false;
            CloudSim.init(numUsers, calendar, traceFlag);

            // Step 2: Create Datacenter
            Datacenter datacenter = createDatacenter("Datacenter_1");

            // Step 3: Create Broker
            DatacenterBroker broker = new DatacenterBroker("Broker_1");
            int brokerId = broker.getId();

            // Step 4: Create VMs
            List<Vm> vmList = new ArrayList<>();
            Vm vm1 = new Vm(0, brokerId, 1000, 1, 2048, 1000, 10000, "Xen", new CloudletSchedulerTimeShared());
            vmList.add(vm1);
            broker.submitVmList(vmList);

            // Step 5: Create Cloudlets
            List<Cloudlet> cloudletList = new ArrayList<>();
            int length = 4000, fileSize = 300, outputSize = 300;
            UtilizationModel model = new UtilizationModelFull();
            Cloudlet cloudlet = new Cloudlet(0, length, 1, fileSize, outputSize, model, model, model);
            cloudlet.setUserId(brokerId);
            cloudletList.add(cloudlet);
            broker.submitCloudletList(cloudletList);

            // Steps 6-7: Start/Stop Simulation
            CloudSim.startSimulation();
            CloudSim.stopSimulation();

            // Step 8: Print Results
            printCloudletResults(broker.getCloudletReceivedList());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Datacenter creation
    private static Datacenter createDatacenter(String name) {
        List<Host> hostList = new ArrayList<>();
        List<Pe> peList = new ArrayList<>();
        peList.add(new Pe(0, new PeProvisionerSimple(1000)));
        int ram = 8192;
        long storage = 1000000;
        int bw = 10000;
        Host host = new Host(
            0,
            new RamProvisionerSimple(ram),
            new BwProvisionerSimple(bw),
            storage,
            peList,
            new VmSchedulerTimeShared(peList)
        );
        hostList.add(host);
        String arch = "x86", os = "Linux", vmm = "Xen";
        double timeZone = 10.0, cost = 3.0, costPerMem = 0.05, costPerStorage = 0.001, costPerBw = 0.0;
        DatacenterCharacteristics characteristics = new DatacenterCharacteristics(
            arch, os, vmm, hostList, timeZone, cost, costPerMem, costPerStorage, costPerBw
        );
        Datacenter datacenter = null;
        try {
            datacenter = new Datacenter(
                name,
                characteristics,
                new VmAllocationPolicySimple(hostList),
                new LinkedList<Storage>(),
                0
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        return datacenter;
    }
    // Output results
    private static void printCloudletResults(List<Cloudlet> list) {
        System.out.println("\n========== CLOUDLET EXECUTION RESULT ==========");
        System.out.println("Cloudlet ID\tSTATUS\tVM ID\tStart Time\tFinish Time\tExecution Time");
        for (Cloudlet cloudlet : list) {
            System.out.println(cloudlet.getCloudletId() + "\t\t" + cloudlet.getStatus()
                + "\t" + cloudlet.getVmId() + "\t" + cloudlet.getExecStartTime()
                + "\t\t" + cloudlet.getFinishTime() + "\t\t" + (cloudlet.getFinishTime() - cloudlet.getExecStartTime()));
        }
    }
}
