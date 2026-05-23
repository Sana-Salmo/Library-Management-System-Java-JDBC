public class device {
    public int device_id;
    private String type;
    private String deviceStatus;
    
    public device(int device_id, String type, String deviceStatus){
        this.device_id = device_id;
        this.type = type;
        this.deviceStatus = "avilable";
    }
    public class device {
        public int device_id;
        private String type;
        private String deviceStatus;
    
        //--------------------------------------------------//
        // class constructor: 
        public device(int device_id, String type, String deviceStatus){
            this.device_id = device_id;
            this.type = type;
            this.deviceStatus = "avilable";
        }
    
        //--------------------------------------------------//
        // methods: checkout, return:
        // checkoutDevice:
        public void checkoutDevice() {
            if (this.deviceStatusstatus.equals("available")) {
                this.deviceStatusstatus = "checked out";
                System.out.println("Device with the ID " + this.device_id + " has been checked out.");
            } else {
                System.out.println("Device with the ID " + this.device_id + " is not available for checkout.");
            }
        }
    
        // returnDevice:
        public void returnDevice() {
            if (this.deviceStatusstatus.equals("checked out")) {
                this.deviceStatusstatus = "available";
                System.out.println("Device with the ID " + this.device_id + " has been returned.");
            } else {
                System.out.println("device with the ID " + this.device_id + " is not checked out.");
            }
        }
    
        //----------------------------------------------------//
        // class device setters and getters:
        // type setter:
        public void setType(String type){
            if (type == " laptop" || type=="ipad"){
                this.type=type;
            }
            else{System.out.println("You need to enter laptop or ipad...");}
        }
    
        // type getter:
        public String getType(){
            return this.type; 
        }
    
        // status setter:
        public void setdeviceStatus(String deviceStatus){
            if (deviceStatus == "avilable" || deviceStatus=="checkout"){
                this.deviceStatus=deviceStatus;
            }
            else{System.out.println("You need to enter avilable or checkout...");}
        }
    
        // status getter:
        public String getdeviceStatus(){
            return this.deviceStatus; 
        }
    }
    public String getType(){
        return this.type; 
    }
    public void setType(String type){
        if (type == " laptop" || type=="ipad"){
            this.type=type;
        }
        else{System.out.println("You need to enter laptop or ipad...");}
    }
    public String getdeviceStatus(){
        return this.deviceStatus; 
    }
    public void setdeviceStatus(String deviceStatus){
        if (deviceStatus == "avilable" || deviceStatus=="checkout"){
            this.deviceStatus=deviceStatus;
        }
        else{System.out.println("You need to enter avilable or checkout...");}
    }

    //public void addDevice(Device device) {
        //availableDevices[availableCount++] = device;
    //}

    //void checkoutDevices(int device_id) {
    //    this.checkouts = this.acc.checkouts + 1;
    //    this.deviceStatus = "checked out";
    //    System.out.println("Device with id: " + device_id + "has been checked");
    //    }

}