/**
 * @author Aurellia Yemima Tomy (2472001)
 */
public class TimeConverter {
    private Integer second;

    public TimeConverter() {
    }
    public TimeConverter(Integer second) {
        this.second = second;
    }

    public Integer getSecond() {
        return second;
    }

    public void setSecond(Integer second) {
        this.second = second;
    }

    /**
     *
     * method for converter Time
     */
    public String showTime(){
        int  hour = second / 3600;
        int minute = (second % 3600) / 60;
        int seconds = second % 60;
        return String.format("%02d:%02d:%02d", hour, minute,seconds);
    }
}
