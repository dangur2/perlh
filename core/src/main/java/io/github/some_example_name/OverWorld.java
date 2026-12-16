package io.github.some_example_name;

import com.badlogic.gdx.graphics.OrthographicCamera;

public class OverWorld {
    private final TileManager tileManager;
    private final WorldSpawn worldSpawn;

    public OverWorld(){
        tileManager = new TileManager("Maps/main.tmx");
        worldSpawn = new WorldSpawn();
    }

    public void draw(OrthographicCamera camera){
        tileManager.draw(camera);
    }
    public void dispose(){
        tileManager.dispose();
    }
}
