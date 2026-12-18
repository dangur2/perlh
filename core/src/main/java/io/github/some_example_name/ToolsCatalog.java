package io.github.some_example_name;

import com.badlogic.gdx.graphics.Texture;

public class ToolsCatalog {
    public static ToolType IRONSHOVEL;
    public static ToolType IRONWATERCAN;

    
    public void loadTools(){
        IRONSHOVEL = new ToolType("Iron Shovel", "Use to dig", 1, 50, new Texture("Items/shovel.png"), ItemType.SHOVEL, ItemTier.IRON);
        IRONWATERCAN = new ToolType("Iron Watercan", "Use to water crops", 1, 50, new Texture("Items/waterCan.png"), ItemType.WATERCAN, ItemTier.IRON); 
    }
}
