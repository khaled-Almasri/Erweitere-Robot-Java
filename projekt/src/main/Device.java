abstract class Device {
    protected boolean powerOn;

    public Device() {
        this.powerOn = false;
    }
    protected boolean isPowerOn() {
        return this.powerOn;
    }
    abstract void powerOn();
    abstract void powerOff();

    public boolean equals(Object obj) {
        // Wenn es dasselbe Objekt ist, sind die Objekte gleich
        if ( this == obj){
            return true;
        }

        // Überprüfe, ob das Objekt null ist oder nicht vom Typ Device
        if (obj == null || getClass() !=obj.getClass() ) {
            return false;
        }
        // Vergleich der spezifischen Attributen (powerOn)
        Device otherDevice = ( Device) obj;
        return this.powerOn == otherDevice.powerOn;
    }
}
