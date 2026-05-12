// Experiment 1: Custom Cloud Scheduling Simulation with CloudSim
// NOTE: This code requires CloudSim 3.0.3 or compatible library and will not compile/run without it
// Instruction: Download CloudSim and add as external library to project for compilation.

package org.cloudbus.cloudsim.custom;

import java.util.*;
import org.cloudbus.cloudsim.*;
import org.cloudbus.cloudsim.core.CloudSim;
import org.cloudbus.cloudsim.provisioners.*;

public class CustomSchedulingSimulation {
    public static void main(String[] args) {
        try {
            int numUsers = 1;
            Calendar calendar = Calendar.getInstance();
            boolean traceFlag = false;
            CloudSim.init(numUsers, calendar, traceFlag);

            Datacenter datacenter = createDatacenter("Datacenter_1");
            PriorityDatacenterBroker broker = new PriorityDatacenterBroker("PriorityBroker");

            int brokerId = broker.getId();
            List<Vm> vmlist = createVMs(brokerId, 2);
            List<Cloudlet> cloudletList = createCloudlets(brokerId, 5);

            broker.submitVmList(vmlist);
            broker.submitCloudletList(cloudletList);

            CloudSim.startSimulation();
            List<Cloudlet> resultList = broker.getCloudletReceivedList();
            CloudSim.stopSimulation();
            printResults(resultList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static Datacenter createDatacenter(String name) {
        List<Host> hostList = new ArrayList<>();
        int mips = 1000;
        int ram = 8192;
        long storage = 1000000;
        int bw = 10000;
        List<Pe> peList = new ArrayList<>();
        peList.add(new Pe(0, new PeProvisionerSimple(mips)));
        hostList.add(new Host(
            0,
            new RamProvisionerSimple(ram),
            new BwProvisionerSimple(bw),
            storage,
            peList,
            new VmSchedulerTimeShared(peList)
        ));
        DatacenterCharacteristics characteristics = new DatacenterCharacteristics(
            "x86", "Linux", "Xen", hostList, 10.0, 3.0, 0.05, 0.1, 0.1
        );
        try {
            return new Datacenter(
                name,
                characteristics,
                new VmAllocationPolicySimple(hostList),
                new ArrayList<Storage>(),
                0
            );
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private static List<Vm> createVMs(int brokerId, int vms) {
        List<Vm> list = new ArrayList<>();
        int mips = 1000, ram = 1024, bw = 1000, pesNumber = 1;
        long size = 10000;
        String vmm = "Xen";
        for (int i = 0; i < vms; i++) {
            Vm vm = new Vm(i, brokerId, mips, pesNumber, ram, bw, size, vmm, new CloudletSchedulerTimeShared());
            list.add(vm);
        }
        return list;
    }

    private static List<Cloudlet> createCloudlets(int brokerId, int cloudlets) {
        List<Cloudlet> list = new ArrayList<>();
        long fileSize = 300, outputSize = 300;
        int pesNumber = 1;
        UtilizationModel utilizationModel = new UtilizationModelFull();
        for (int i = 0; i < cloudlets; i++) {
            long length = (i + 1) * 1000;
            Cloudlet cloudlet = new Cloudlet(
                i, length, pesNumber, fileSize, outputSize,
                utilizationModel, utilizationModel, utilizationModel
            );
            cloudlet.setUserId(brokerId);
            list.add(cloudlet);
        }
        return list;
    }

    private static void printResults(List<Cloudlet> list) {
        System.out.println("\nCloudlet ID\tSTATUS\tVM ID\tExecution Time");
        for (Cloudlet c : list) {
            System.out.println(
                c.getCloudletId() + "\t\t" + c.getStatus() + "\t" + c.getVmId() + "\t" + c.getActualCPUTime()
            );
        }
    }
}

// --- PriorityDatacenterBroker ---
// Place this class in the same package (org.cloudbus.cloudsim.custom) as above.
class PriorityDatacenterBroker extends DatacenterBroker {
    public PriorityDatacenterBroker(String name) throws Exception {
        super(name);
    }
    @Override
    protected void submitCloudlets() {
        List<Cloudlet> cloudletList = getCloudletList();
        // Sort by cloudlet length (descending)
        Collections.sort(cloudletList, new Comparator<Cloudlet>() {
            @Override
            public int compare(Cloudlet c1, Cloudlet c2) {
                return Long.compare(c2.getCloudletLength(), c1.getCloudletLength());
            }
        });
        for (Cloudlet cloudlet : cloudletList) {
            int vmIndex = cloudlet.getCloudletId() % getVmsCreatedList().size();
            cloudlet.setVmId(getVmsCreatedList().get(vmIndex).getId());
            sendNow(
                getVmsCreatedList().get(vmIndex).getId(),
                org.cloudbus.cloudsim.core.CloudSimTags.CLOUDLET_SUBMIT,
                cloudlet
            );
        }
        cloudletList.clear();
    }
}
