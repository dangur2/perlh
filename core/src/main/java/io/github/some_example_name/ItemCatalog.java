package io.github.some_example_name;

import com.badlogic.gdx.graphics.Texture;

public class ItemCatalog {
    
    public static ItemStack STONE;

    public void load(){
        STONE = new ItemStack(new ItemData("Rock", "used in recipes", 99, 1, new Texture("Items/rock.png")), 1);
    }
}
