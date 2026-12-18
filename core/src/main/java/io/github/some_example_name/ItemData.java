package io.github.some_example_name;

import com.badlogic.gdx.graphics.Texture;

public class ItemData {
    public String name;
    public String desc;
    public int maxStack;
    public int sellPrice;
    public Texture sprite;

    public ItemData(String name, String desc, int maxStack, int sellPrice, Texture sprite){
        this.name = name;
        this.desc = desc;
        this.maxStack = maxStack;
        this.sellPrice = sellPrice;
        this.sprite = sprite;
    }
}
