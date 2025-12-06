package com.example.calcege;

import android.os.Parcel;
import android.os.Parcelable;

public class DirectionItem implements Parcelable {
    String direction_name;
    int math_score, rus_score, it_score, chemistry_score, social_score, physics_score, foreign_score;

    public DirectionItem(String direction_name, int math_score, int rus_score, int it_score, int chemistry_score, int social_score, int physics_score, int foreign_score) {
        this.direction_name = direction_name;
        this.math_score = math_score;
        this.rus_score = rus_score;
        this.it_score = it_score;
        this.chemistry_score = chemistry_score;
        this.social_score = social_score;
        this.physics_score = physics_score;
        this.foreign_score = foreign_score;
    }

    public String getDirection_name() {
        return direction_name;
    }

    public void setDirection_name(String direction_name) {
        this.direction_name = direction_name;
    }

    public int getMath_score() {
        return math_score;
    }

    public void setMath_score(int math_score) {
        this.math_score = math_score;
    }

    public int getRus_score() {
        return rus_score;
    }

    public void setRus_score(int rus_score) {
        this.rus_score = rus_score;
    }

    public int getIt_score() {
        return it_score;
    }

    public void setIt_score(int it_score) {
        this.it_score = it_score;
    }

    public int getChemistry_score() {
        return chemistry_score;
    }

    public void setChemistry_score(int chemistry_score) {
        this.chemistry_score = chemistry_score;
    }

    public int getSocial_score() {
        return social_score;
    }

    public void setSocial_score(int social_score) {
        this.social_score = social_score;
    }

    public int getPhysics_score() {
        return physics_score;
    }

    public void setPhysics_score(int physics_score) {
        this.physics_score = physics_score;
    }

    public int getForeign_score() {
        return foreign_score;
    }

    public void setForeign_score(int foreign_scor) {
        this.foreign_score = foreign_scor;
    }

    protected DirectionItem(Parcel in) {
        direction_name = in.readString();
        math_score = in.readInt();
        rus_score = in.readInt();
        it_score = in.readInt();
        chemistry_score = in.readInt();
        social_score = in.readInt();
        physics_score = in.readInt();
        foreign_score = in.readInt();
    }

    public static final Parcelable.Creator<DirectionItem> CREATOR = new Parcelable.Creator<DirectionItem>() {
        @Override
        public DirectionItem createFromParcel(Parcel in) {
            return new DirectionItem(in);
        }

        @Override
        public DirectionItem[] newArray(int size) {
            return new DirectionItem[size];
        }
    };

    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(direction_name);

        dest.writeInt(math_score);
        dest.writeInt(rus_score);
        dest.writeInt(it_score);
        dest.writeInt(chemistry_score);
        dest.writeInt(social_score);
        dest.writeInt(physics_score);
        dest.writeInt(foreign_score);
    }
}
