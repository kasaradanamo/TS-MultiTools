package net.kasara.ts_multitools.neoforge;

import net.kasara.tokorotenslime.api.TokorotenSlimeAPI;
import net.kasara.ts_multitools.client.SlimePullProperty;
import net.kasara.ts_multitools.client.option.ModKeyMappingsCommon;
import net.kasara.ts_multitools.client.render.block.PedestalRenderRegistry;
import net.kasara.ts_multitools.client.render.entity.SlimeArrowRenderer;
import net.kasara.ts_multitools.entity.SlimeArrowEntity;
import net.kasara.ts_multitools.network.ModPacketsCommon;
import net.kasara.ts_multitools.neoforge.client.ModClientEvents;
import net.kasara.ts_multitools.neoforge.client.option.ModKeyMappings;
import net.kasara.ts_multitools.neoforge.entity.ModEntities;
import net.kasara.ts_multitools.neoforge.network.ModPackets;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(value = TSMultiTools.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = TSMultiTools.MOD_ID, value = Dist.CLIENT)
public class TSMultiToolsClient {

    public TSMultiToolsClient(IEventBus modEventBus) {
        // クライアント→サーバー送信ブリッジ
        ModPacketsCommon.SEND_TO_SERVER = ModPackets::sendToServer;

        ModKeyMappingsCommon.MODE_TOGGLE = ModKeyMappings.MODE_TOGGLE;

        modEventBus.addListener(this::onClientSetup);

        // クライアントイベント登録
        ModClientEvents.register();

        // キーマッピング登録
        modEventBus.addListener(this::registerKeys);

        // レンダリング登録
        modEventBus.addListener(this::registerRenderers);

        // スライムの弓の見た目で使う引き絞りの進み具合を登録
        modEventBus.addListener(this::registerItemModelProperties);
    }

    private void registerItemModelProperties(RegisterEvent event) {
        event.register(ClientRegistries.RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE, SlimePullProperty.ID, () -> SlimePullProperty.MAP_CODEC);
    }

    private void onClientSetup(FMLClientSetupEvent event) {
        // 台座描画
        PedestalRenderRegistry.register();
    }

    private void registerKeys(RegisterKeyMappingsEvent event) {
        // Slimeのモード変更キー登録
        event.register(ModKeyMappings.MODE_TOGGLE);

        // 登録完了ログを出力
        TSMultiTools.LOGGER.info("Registering addon Mod Key Mappings for "+ TokorotenSlimeAPI.getModId() +" (from " + TSMultiTools.MOD_ID + ")");
    }

    private void registerRenderers(RegisterEvent event) {
        // スライム矢の描画
        event.register(ClientRegistries.ENTITY_RENDERER, helper -> {
            EntityRendererProvider<SlimeArrowEntity> slimeArrow = SlimeArrowRenderer::new;
            helper.register(ModEntities.SLIME_ARROW.getId(), slimeArrow);

            // 登録完了ログを出力
            TSMultiTools.LOGGER.info("Registering addon Mod Renderers for "+ TokorotenSlimeAPI.getModId() +" (from " + TSMultiTools.MOD_ID + ")");
        });
    }
}
