package io.github.some_example_name;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {
    private SpriteBatch batch;
    private Player player;
    private OverWorld overWorld;
    private OrthographicCamera camera;
    private OrthographicCamera hudCamera;
    private Viewport viewPort;
    private Viewport hudViewPort;
    private HudView hudView;

    @Override
    public void create() {
        player = new Player();
        batch = new SpriteBatch();
        overWorld = new OverWorld();
        camera = new OrthographicCamera();
        hudCamera = new OrthographicCamera();

        hudCamera.setToOrtho(false, 640, 360);

        viewPort = new FitViewport(Globals.VIEWPORT_WIDTH, Globals.VIEWPORT_HEIGHT, camera);
        viewPort.update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), true);
        camera.position.set(camera.viewportWidth / 2f, camera.viewportHeight / 2f, 0);
        camera.update();

        hudViewPort = new FitViewport(Globals.VIEWPORT_WIDTH, Globals.VIEWPORT_HEIGHT, hudCamera);
        hudView = new HudView(hudViewPort);

        InputMultiplexer multiplexer = new InputMultiplexer();

        multiplexer.addProcessor(hudView);
        Gdx.input.setInputProcessor(multiplexer);
    }
    @Override
    public void resize(int width, int height){
        viewPort.update(width, height);
        hudViewPort.update(width, height);
    }
    @Override
    public void render() {
        ScreenUtils.clear(Color.BLACK);
        float delta = Gdx.graphics.getDeltaTime();

        update(delta);
        draw();
    }
    @Override
    public void dispose() {
        batch.dispose();
    }
    private void update(float delta){
        player.update(delta);
        camera.position.set(player.positionX + 16 , player.positionY + 16,0);
        camera.update();
    }

    private void draw(){
        viewPort.apply();
        
        overWorld.draw(camera);

        batch.setProjectionMatrix(camera.combined);

        batch.begin();
        player.draw(batch);
        batch.end();

        batch.setProjectionMatrix(hudCamera.combined);
        batch.begin();
        hudView.draw(batch);
        batch.end();
    }
}
