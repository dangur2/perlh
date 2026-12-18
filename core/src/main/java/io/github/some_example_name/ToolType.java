package io.github.some_example_name;

import com.badlogic.gdx.graphics.Texture;

public class ToolType extends ItemData{

    public ItemType itemType;
    public ItemTier itemTier;

    public ToolType(String name, String desc, int maxStack, int sellPrice, Texture sprite, ItemType itemType, ItemTier itemTier){
        super(name, desc, 1, sellPrice, sprite);
        this.itemType = itemType;
        this.itemTier = itemTier;
    }
}
