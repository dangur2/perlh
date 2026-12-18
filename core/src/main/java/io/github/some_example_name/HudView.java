package io.github.some_example_name;

import java.util.ArrayList;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.Viewport;

public class HudView extends InputAdapter{
    private Texture hotbarSlot, hotbarSlotSelected;
    private final ArrayList<Rectangle> hotbarSlots = new ArrayList<>();
    private int selectedSlot;
    private final Viewport viewPort;

    public HudView(Viewport viewPort) {
        loadHotbar();
        loadSprites();
        this.viewPort = viewPort;
    }
    @Override
    public boolean touchDown (int screenX, int screenY, int pointer, int button) {
        Vector2 mousePos = viewPort.unproject(new Vector2(screenX, screenY));
        
        if(button == Input.Buttons.LEFT){
            for(int i = 0; i < hotbarSlots.size(); i++){
                if(hotbarSlots.get(i).contains(mousePos.x, mousePos.y)){
                    System.out.println(i);
                    selectSlot(i);
                    return true;
                }
            }
        }
        return false;
	}
    private void selectSlot(int slot){
        selectedSlot = slot;
        
    }
    private void loadHotbar() {
        for (int i = 0; i < Globals.HOTBAR_SIZE; i++) {
            hotbarSlots.add(new Rectangle(140 + (i * 42), 19, 38, 38));
        }
    }
    private void loadSprites(){
        hotbarSlot = new Texture("Sprites/hotBarSlot.png");
        hotbarSlotSelected = new Texture("Sprites/hotbarSlotPressed.png");
    }

    public void draw(SpriteBatch batch) {
        for (Rectangle i : hotbarSlots) {
            batch.draw(hotbarSlot, i.x, i.y);
        }
        batch.draw(hotbarSlotSelected, hotbarSlots.get(selectedSlot).x, hotbarSlots.get(selectedSlot).y);
    }
    public void dispose(){
        hotbarSlot.dispose();
        hotbarSlotSelected.dispose();
    }
}
