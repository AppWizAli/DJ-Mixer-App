package com.funchal.djmashup.Adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import java.util.ArrayList;


public class Vp_Adapter extends FragmentPagerAdapter {
    private final ArrayList<Fragment> fragmentArrayList = new ArrayList<>();
    private final ArrayList<String> fragmenttitle = new ArrayList<>();

    public Vp_Adapter(FragmentManager fragmentManager) {
        super(fragmentManager);
    }

    @Override 
    public Fragment getItem(int i) {
        return this.fragmentArrayList.get(i);
    }

    @Override 
    public int getCount() {
        return this.fragmentArrayList.size();
    }

    public void addFragment(Fragment fragment, String str) {
        this.fragmentArrayList.add(fragment);
        this.fragmenttitle.add(str);
    }

    @Override 
    public CharSequence getPageTitle(int i) {
        return this.fragmenttitle.get(i);
    }
}
