package fiskfille.tf.asm;

import cpw.mods.fml.relauncher.IFMLLoadingPlugin;
import cpw.mods.fml.relauncher.IFMLLoadingPlugin.MCVersion;
import cpw.mods.fml.relauncher.IFMLLoadingPlugin.TransformerExclusions;
import fiskfille.tf.asm.transformers.ClassTransformerEntity;
import fiskfille.tf.asm.transformers.ClassTransformerGuiContainer;
import fiskfille.tf.asm.transformers.ClassTransformerModelBiped;
import fiskfille.tf.asm.transformers.ClassTransformerRenderPlayer;

import java.util.Map;

@MCVersion("1.7.10")
@TransformerExclusions("fiskfille.tf.asm")
public final class TFLoadingPlugin implements IFMLLoadingPlugin {
	public static boolean loaded;

	private static final String[] transformers = new String[]{ClassTransformerRenderPlayer.class.getName(), ClassTransformerEntity.class.getName(), ClassTransformerModelBiped.class.getName(), ClassTransformerGuiContainer.class.getName()};

	@Override
	public String[] getASMTransformerClass() {
		return transformers;
	}

	@Override
	public String getAccessTransformerClass() {
		return null;
	}

	@Override
	public String getModContainerClass() {
		return null;
	}

	@Override
	public String getSetupClass() {
		return null;
	}

	@Override
	public void injectData(final Map<String, Object> data) {
		TFTranslator.obfuscatedEnv = (Boolean) data.get("runtimeDeobfuscationEnabled");
		loaded = true;
	}
}
