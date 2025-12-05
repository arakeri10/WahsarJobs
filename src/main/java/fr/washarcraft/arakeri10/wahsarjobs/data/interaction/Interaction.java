package fr.washarcraft.arakeri10.wahsarjobs.data.interaction;

public class Interaction {

    private String name;
    private String displayName;
    private String toolType;
    private String jobs;
    private String reward;
    private float xp;
    private String replace;
    private int waitTime;



    public Interaction(String name, String displayName, String toolType, String jobs, String reward, float xp, int waitTime, String replace) {

        this.name = name;
        this.displayName = displayName;
        this.toolType = toolType;
        this.jobs = jobs;
        this.reward = reward;
        this.xp = xp;
        this.replace = replace;
        this.waitTime = waitTime;

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getToolType() {
        return this.toolType;
    }

    public void setToolType(String type) {
        this.toolType = type;
    }

    public String getJobs() {
        return jobs;
    }

    public void setJobs(String jobs) {
        this.jobs = jobs;
    }

    public float getXp() {
        return xp;
    }

    public void setXp(float xp) {
        this.xp = xp;
    }

    public String getReplace() {
        return replace;
    }

    public void setReplace(String replace) {
        this.replace = replace;
    }

    public String getReward() {
        return this.reward;
    }

    public void setReward(String reward) {
        this.reward = reward;
    }

    public int getWaitTime() {
        return waitTime;
    }

    public void setWaitTime(int waitTime) {
        this.waitTime = waitTime;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }
}
