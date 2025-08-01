package example.deisgnSample;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class BatchJob {

    private static final Logger logger = Logger.getLogger(BatchJob.class.getName());

    public static void main(String[] args) {
        JobRepository jobRepository = new InMemoryJobRepository();
        logger.info("Batch Job Application");

        // Simulate registering new job
        Job job = new Job("Job1", "Job1 Description");
        jobRepository.registerJob(job);

        // Simulate multiple job executions
        JobExecution jobExecution1 = new JobExecution(job, "Job1 Execution1");
        JobExecution jobExecution2 = new JobExecution(job, "Job1 Execution2");

        // Simulate querying status of job execution
        logger.info("Job Execution Status: " + jobExecution1.getStatus());

        // Simulate update of status for job execution
        jobExecution1.setStatus(JobStatus.COMPLETED);
        logger.info("Updated Job Execution Status: " + jobExecution1.getStatus());

        // Simulate un-registering job
        jobRepository.unregisterJob(job);

        // Simulate defining job execution dependencies
        jobExecution2.addDependency(jobExecution1);
    }

    public static class Job {
        private final String name;
        private final String description;

        public Job(String name, String description) {
            this.name = name;
            this.description = description;
        }

        public String getName() {
            return name;
        }

        public void unregister() {
            logger.info("Unregistered Job: " + name);
        }
    }

    public static class JobExecution {
        private final Job job;
        private String name;
        private JobStatus status;
        private List<JobExecution> dependencies = new ArrayList<>();

        public JobExecution(Job job, String name) {
            this.job = job;
            this.name = name;
            this.status = JobStatus.RUNNING;
        }

        public JobStatus getStatus() {
            return status;
        }

        public void setStatus(JobStatus status) {
            this.status = status;
        }

        public void addDependency(JobExecution dependency) {
            dependencies.add(dependency);
        }
    }

    public enum JobStatus {
        RUNNING,
        COMPLETED,
        FAILED
    }

    public interface JobRepository {
        void registerJob(Job job);
        void unregisterJob(Job job);
    }

    public static class InMemoryJobRepository implements JobRepository {
        private Map<String, Job> jobs = new HashMap<>();

        @Override
        public void registerJob(Job job) {
            jobs.put(job.getName(), job);
            logger.info("Registered Job: " + job.getName());
        }

        @Override
        public void unregisterJob(Job job) {
            jobs.remove(job.getName());
            job.unregister();
        }
    }
}