package mocha.yusuf.film2;

import android.os.Parcel;
import android.os.Parcelable;

public class Tv implements Parcelable {
    private String title;
    private String description;
    private String score;
    private int year;
    private int image;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getScore() {
        return score;
    }

    public void setScore(String score) {
        this.score = score;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }


    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.title);
        dest.writeString(this.description);
        dest.writeString(this.score);
        dest.writeInt(this.year);
        dest.writeInt(this.image);
    }

    public Tv() {
    }

    protected Tv(Parcel in) {
        this.title = in.readString();
        this.description = in.readString();
        this.score = in.readString();
        this.year = in.readInt();
        this.image = in.readInt();
    }

    public static final Creator<Tv> CREATOR = new Creator<Tv>() {
        @Override
        public Tv createFromParcel(Parcel source) {
            return new Tv(source);
        }

        @Override
        public Tv[] newArray(int size) {
            return new Tv[size];
        }
    };
}
