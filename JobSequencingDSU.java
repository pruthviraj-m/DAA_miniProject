import java.util.*;


class Job {
    int id, deadline, profit;

    Job(int id, int deadline, int profit) {
        this.id = id;
        this.deadline = deadline;
        this.profit = profit;
    }
}


class DSU {
    int[] parent;

    DSU(int size) {
        parent = new int[size + 1];
        for (int i = 0; i <= size; i++) {
            parent[i] = i;
        }
    }

    int find(int s) {
        if (parent[s] == s)
            return s;
        return parent[s] = find(parent[s]);
    }


    void union(int u, int v) {
        parent[u] = v;
    }
}

public class JobSequencingDSU {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of jobs: ");
        int n = sc.nextInt();

        List<Job> jobs = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            System.out.println("Enter details for Job " + i + ":");

            System.out.print("Deadline: ");
            int deadline = sc.nextInt();

            System.out.print("Profit: ");
            int profit = sc.nextInt();

            jobs.add(new Job(i, deadline, profit));
        }

        Collections.sort(jobs, (a, b) -> b.profit - a.profit);

        int maxDeadline = 0;
        for (Job job : jobs) {
            maxDeadline = Math.max(maxDeadline, job.deadline);
        }

        DSU dsu = new DSU(maxDeadline);

        int totalProfit = 0;
        int jobCount = 0;

        List<Integer> scheduledJobs = new ArrayList<>();

        for (Job job : jobs) {
            int availableSlot = dsu.find(job.deadline);

            if (availableSlot > 0) {
                dsu.union(availableSlot, availableSlot - 1);
                totalProfit += job.profit;
                jobCount++;
                scheduledJobs.add(job.id);
            }
        }


        System.out.println("\n--- Result ---");
        System.out.println("Number of jobs done: " + jobCount);
        System.out.println("Total profit: " + totalProfit);
        System.out.println("Jobs scheduled: " + scheduledJobs);

        sc.close();
    }
}


