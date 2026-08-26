package org.example;

public class Player {
    private String name;
    private int age;
    private int speed;
    private int finishing;
    private int passing;
    private int dribbling;
    private int shooting;
    private int defending;
    private int physicality;
    private int heading;
    private int stamina;
    private Positions position;
    private int tackling;
    private int vision;
    private int crossing;
    private int workRate;


public Player (String name, int age, int speed, int finishing, int passing, int dribbling, int shooting, int defending, int physicality, int heading, int stamina, Positions position, int tackling, int vision, int crossing, int workRate) {
    this.name = name;
    this.age = age;
    this.speed = speed;
    this.finishing = finishing;
    this.passing = passing;
    this.dribbling = dribbling;
    this.shooting = shooting;
    this.defending = defending;
    this.physicality = physicality;
    this.heading = heading;
    this.stamina = stamina;
    this.position = position;
    this.tackling = tackling;
    this.vision = vision;
    this.crossing = crossing;
    this.workRate = workRate;



    }
    public String getName() {
        return name;
    }

    public  int getAge() {
        return age;
    }
    public   int getSpeed() {
        return speed;
    }
    public  int getFinishing() {
        return finishing;
    }

    public  int getPassing() {
        return passing;
    }
    public  int getDribbling() {
        return dribbling;
    }
    public int getShooting() {
        return shooting;
    }
    public int getDefending() {
        return defending;
    }
    public int getPhysicality() {
        return physicality;
    }
    public int getHeading() {
        return heading;
    }
    public  int getStamina() {
        return stamina;
    }
    public Positions getPosition() {
        return position;
    }
    public int getTackling() {
        return tackling;
    }
    public int getVision() {
        return vision;
    }
    public int getCrossing() {
        return crossing;
    }
    public int getWorkRate() {
        return workRate;
    }


    public void setName(String name) {
        this.name = name;
    }
    public void setFinishing(int finishing) {
        this.finishing = finishing;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void setSpeed(int speed) {
        this.speed = speed;
    }
    public void setPassing(int passing) {
        this.passing = passing;
    }
    public  void setDribbling(int dribbling) {
        this.dribbling = dribbling;
    }
    public void setShooting(int shooting) {
        this.shooting = shooting;
    }
    public void setDefending(int defending) {
        this.defending = defending;
    }
    public void setPhysicality(int physicality) {
        this.physicality = physicality;
    }
    public void setHeading(int heading) {
        this.heading = heading;
    }
    public void setStamina(int stamina) {
        this.stamina = stamina;
    }
    public void setPosition(Positions position) {
        this.position = position;
    }
    public void setTackling(int tackling) {
        this.tackling = tackling;
    }
    public void setVision(int vision) {
        this.vision = vision;
    }
    public void setCrossing(int crossing) {
        this.crossing = crossing;
    }
    public void setWorkRate(int workRate) {
        this.workRate = workRate;
    }

}