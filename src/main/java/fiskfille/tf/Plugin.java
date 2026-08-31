package fiskfille.tf;

import com.gtnewhorizon.gtnhmixins.IEarlyMixinLoader;
import cpw.mods.fml.relauncher.IFMLLoadingPlugin.MCVersion;
import cpw.mods.fml.relauncher.IFMLLoadingPlugin.TransformerExclusions;

import java.util.Collections;
import java.util.List;
import java.util.Set;

@MCVersion("1.7.10")
@TransformerExclusions("fiskfille.tf.asm")
public final class Plugin implements IEarlyMixinLoader {
	@Override
	public String getMixinConfig() {
		return "mixins.transformers.json";
	}

	@Override
	public List<String> getMixins(Set<String> loadedCoreMods) {
		return Collections.emptyList();
	}
}
