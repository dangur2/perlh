package io.github.some_example_name;

public class ItemStack {
    public ItemData item;
    public int quantity;

    public ItemStack(ItemData item, int quantity){
        this.item = item;
        this.quantity = quantity;
    }
}
