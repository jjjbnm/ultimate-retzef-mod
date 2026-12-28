const test = require('node:test');
const assert = require('node:assert/strict');
const fs = require('node:fs');
const path = require('node:path');

const root = path.join(__dirname, '..', 'src', 'main', 'resources');
const namespace = 'ultimate_retzef_mod';
const assets = (...parts) => path.join(root, 'assets', namespace, ...parts);
const data = (...parts) => path.join(root, 'data', namespace, ...parts);
const read = (file) => JSON.parse(fs.readFileSync(file, 'utf8'));
const source = fs.readFileSync(path.join(__dirname, '..', 'src/main/java/com/retzef/ultimate/UltimateRetzefMod.java'), 'utf8');
const registered = (kind) => [...source.matchAll(new RegExp('register' + kind + '\\("([^"]+)"', 'g'))].map((match) => match[1]);
const blocks = registered('Block');
const items = [...registered('Item'), ...blocks];
const materials = ['ruby', 'sapphire', 'retzefium'];

test('registered items have inventory models and English and Hebrew names', () => {
  const languages = ['en_us', 'he_il'].map((locale) => read(assets('lang', locale + '.json')));
  for (const name of items) {
    const definition = read(assets('items', name + '.json'));
    assert.equal(definition.model.type, 'minecraft:model', name);
    assert.equal(definition.model.model, namespace + ':item/' + name);
    assert.ok(fs.existsSync(assets('models/item', name + '.json')), name);
    const translation = (blocks.includes(name) ? 'block.' : 'item.') + namespace + '.' + name;
    for (const language of languages) assert.ok(language[translation], translation);
  }
});

test('registered blocks have states, models and textures', () => {
  for (const name of blocks) {
    assert.equal(read(assets('blockstates', name + '.json')).variants[''].model, namespace + ':block/' + name);
    const model = read(assets('models/block', name + '.json'));
    assert.equal(model.textures.all, namespace + ':block/' + name);
    const png = fs.readFileSync(assets('textures/block', name + '.png'));
    assert.equal(png.subarray(1, 4).toString(), 'PNG', name);
    assert.equal(png.readUInt32BE(16), 16, name);
    assert.equal(png.readUInt32BE(20), 16, name);
  }
});

test('ore generation, mining tags and silk touch drops agree', () => {
  const tag = (name) => read(path.join(root, 'data/minecraft/tags/block', name + '.json')).values;
  for (const material of materials) {
    const ore = material + '_ore';
    const deep = 'deepslate_' + ore;
    const feature = read(data('worldgen/configured_feature', ore + '.json'));
    assert.equal(feature.config.targets[0].state.Name, namespace + ':' + ore);
    assert.equal(feature.config.targets[1].state.Name, namespace + ':' + deep);
    assert.equal(read(data('worldgen/placed_feature', ore + '.json')).feature, namespace + ':' + ore);
    for (const block of [ore, deep]) {
      assert.ok(tag('mineable/pickaxe').includes(namespace + ':' + block), block);
      const entries = read(data('loot_table/blocks', block + '.json')).pools[0].entries[0].children;
      assert.equal(entries[0].name, namespace + ':' + block);
      assert.equal(entries[0].conditions[0].predicate.predicates['minecraft:enchantments'][0].enchantments, 'minecraft:silk_touch');
      assert.equal(entries[1].name, namespace + ':' + material);
      assert.ok(entries[1].functions.some((entry) => entry.enchantment === 'minecraft:fortune'));
    }
    const tier = material === 'ruby' ? 'needs_iron_tool' : 'needs_diamond_tool';
    assert.ok(tag(tier).includes(namespace + ':' + deep), deep);
  }
});

test('recipes use current ingredient syntax and reference registered items', () => {
  const directory = data('recipe');
  for (const file of fs.readdirSync(directory)) {
    const recipe = read(path.join(directory, file));
    const ingredients = [...Object.values(recipe.key || {}), ...(recipe.ingredients || [])];
    for (const ingredient of ingredients) {
      assert.equal(typeof ingredient, 'string', file);
      if (ingredient.startsWith(namespace + ':')) {
        assert.ok(items.includes(ingredient.slice(namespace.length + 1)), file);
      }
    }
    assert.ok(items.includes(recipe.result.id.slice(namespace.length + 1)), file);
  }
});

test('deepslate ores use deepslate sounds', () => {
  for (const material of materials) {
    const registration = 'registerBlock("deepslate_' + material + '_ore",\n            BlockBehaviour.Properties.of().mapColor(MapColor.DEEPSLATE).sound(SoundType.DEEPSLATE)';
    assert.ok(source.includes(registration), material);
  }
});
