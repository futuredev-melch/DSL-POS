package model;

public class User{

    int userID;
    String userName;
    String fullName;
    String role;
    String status;

    public User(int userID, String userName, String fullName, String role, String status){

        this.userID = userID;
        this.userName = userName;
        this.fullName = fullName;
        this.role = role;
        this.status = status;

    }

    public int getUserID(){
        return userID;
    }
    public String getUserName(){
        return  userName;
    }
    public String getFullName(){
        return fullName;
    }
    public String getRole(){
        return role;
    }
    public String getStatus(){
        return  status;
    }

    public void setUserID(int userID){
        this.userID = userID;
    }
    public void setUserName(String userName){
        this.userName = userName;
    }
    public void setFullName(String fullName){
        this.fullName = fullName;
    }
    public void setRole(String role){
        this.role = role;
    }
    public void setStatus(String status){
        this.status = status;
    }
    

}