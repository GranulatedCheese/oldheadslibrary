package net.oldheads.oldheadslibrary;

import com.mojang.logging.LogUtils;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(OldHeadsLibrary.MOD_ID)
public class OldHeadsLibrary
{
    public static final String MOD_ID = "oldheadslib";
    private static final Logger LOGGER = LogUtils.getLogger();
   

    public OldHeadsLibrary(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();        
    }

   
}
