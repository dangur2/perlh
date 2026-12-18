package io.github.some_example_name;

public class Inventory {
    private final ItemStack[] inventory;
    public Inventory(ItemStack[] inventory){
        this.inventory = inventory;
    }
    public void addItem(ItemStack item){
        for (ItemStack i : inventory) {
            if (i.item == item.item) {
                i.quantity += item.quantity;
                return;
            }
        }
        for (int i = 0; i < inventory.length; i++) {
            if(inventory[i] == null){
                inventory[i] = item;
                return;
            }
        }
    }
}
