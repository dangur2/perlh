package io.github.some_example_name;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class Player extends Entity{

    private final Animation<TextureRegion> walkLeft;
    private final Animation<TextureRegion> walkRight;
    private float animationTime;
    private Inventory inventory;
    
    public Player(){
        setDefaultValues();
        walkLeft = new Animation<>(0.3f,
        new TextureRegion(new Texture("playerLeft_1.png")),
        new TextureRegion(new Texture("playerLeft_2.png")),
        new TextureRegion(new Texture("playerLeft_3.png")),
        new TextureRegion(new Texture("playerLeft_4.png")));

        walkRight = new Animation<>(0.3f,
        new TextureRegion(new Texture("playerRight_1.png")),
        new TextureRegion(new Texture("playerRight_2.png")),
        new TextureRegion(new Texture("playerRight_3.png")),
        new TextureRegion(new Texture("playerRight_4.png")));
    }

    private void setDefaultValues() {
        maxHealth = 100;
        currHealth = 100;
        maxStamina = 100;
        currStamina = 100;
        positionX = 150;
        positionY = 150;
        moveSpeed = 100;
        walkDir = Direction.RIGHT;
        inventory = new Inventory(new ItemStack[36]);
    }
    public void update(float delta){
        animationTime += delta;
        move(delta);
    }
    private void move(float delta){
        float dx = 0, dy = 0;
        float length;
        if (Gdx.input.isKeyPressed(Keys.A) && !Gdx.input.isKeyPressed(Keys.D)) {
            dx = -1;
        } else if (!Gdx.input.isKeyPressed(Keys.A) && Gdx.input.isKeyPressed(Keys.D)){
            dx = 1;
        }
        if (Gdx.input.isKeyPressed(Keys.W) && !Gdx.input.isKeyPressed(Keys.S)) {
            dy = 1;
        } else if (!Gdx.input.isKeyPressed(Keys.W) && Gdx.input.isKeyPressed(Keys.S)){
            dy = -1;
        }

        length = (float) Math.sqrt(dx * dx + dy * dy);

        if (length == 0) {
            return;
        }

        dx = dx / length;
        dy = dy / length;

        float newX = positionX + dx * moveSpeed * delta;
        float newY = positionY + dy * moveSpeed * delta;

        if (dx > 0) {
            walkDir = Direction.RIGHT;
        }
        if (dx < 0) {
            walkDir = Direction.LEFT;
        }

        positionX = newX;
        positionY = newY;
        
    }
    public void draw(SpriteBatch batch){
        TextureRegion walk1 = walkLeft.getKeyFrame(animationTime, true);
        TextureRegion walk2 = walkRight.getKeyFrame(animationTime, true);

        switch(walkDir){
            case LEFT : batch.draw(walk1, positionX, positionY,32,32);
            break;
            case RIGHT : batch.draw(walk2, positionX, positionY,32,32);
            break;
        }
    }
}
