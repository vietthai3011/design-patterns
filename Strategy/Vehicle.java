package Strategy;
public abstract class Vehicle {
    protected Sound sound;

    public void setSound(Sound sound) {
        this.sound = sound;
    }

    public void performSound() {
        sound.getSound();
    }
}
