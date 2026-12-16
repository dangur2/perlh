package io.github.some_example_name;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;

public class TileManager {
    private final TiledMap tileMap;
    private final OrthogonalTiledMapRenderer renderer;

    public TileManager(String pathName){
        tileMap = new TmxMapLoader().load(pathName);
        renderer = new OrthogonalTiledMapRenderer(tileMap);
    }

    public void draw(OrthographicCamera camera){
        renderer.setView(camera);
        renderer.render();
    }
    public void dispose(){
        renderer.dispose();
        tileMap.dispose();
    }
}
