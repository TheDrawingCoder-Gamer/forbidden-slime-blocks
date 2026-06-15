def model(name):
    return "{\"model\": { \"type\": \"minecraft:model\", \"model\": \"coloredslime:block/%s\"}}" % name


colors = ["white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray", "light_gray", "cyan", "purple", "blue", "brown", "green", "red", "black"]

blockType = ["honey_block", "slime_block"]

for color in colors:
    for kind in blockType:
        name = f"{color}_{kind}"
        location = f"src/main/resources/assets/coloredslime/items/{name}.json"

        with open(location, "w") as f:
            f.write(model(name))
