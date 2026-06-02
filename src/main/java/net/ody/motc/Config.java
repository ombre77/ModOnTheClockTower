package net.ody.motc;

import dev.isxander.yacl3.config.v2.api.ConfigClassHandler;
import dev.isxander.yacl3.config.v2.api.SerialEntry;
import dev.isxander.yacl3.config.v2.api.autogen.AutoGen;
import dev.isxander.yacl3.config.v2.api.autogen.TickBox;
import dev.isxander.yacl3.config.v2.api.serializer.GsonConfigSerializerBuilder;
import dev.isxander.yacl3.platform.YACLPlatform;
import net.minecraft.resources.Identifier;

public class Config {
    public static final ConfigClassHandler<Config> HANDLER =
        ConfigClassHandler.createBuilder(Config.class)
            .id(Identifier.fromNamespaceAndPath("motc", "config"))
            .serializer(config -> GsonConfigSerializerBuilder.create(config)
                    .setPath(YACLPlatform.getConfigDir().resolve("motc.json5"))
                .setJson5(true)
                .build())
            .build();

    // for more example stuff check https://github.com/lycanea/mwonMod/blob/master/src/main/java/dev/lycanea/mwonmod/Config.java
    @TickBox
    @AutoGen(category = "ExampleCategory", group = "ExampleGroup")
    @SerialEntry
    public boolean exampleConfig = true; // whatever its set to here is the default value

    @TickBox
    @AutoGen(category = "Developer")
    @SerialEntry
    public boolean ignoreBotCCheck = false;
}
