package net.kasara.ts_multitools.fabric;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

import net.kasara.tokorotenslime.api.TokorotenSlimeAPI;
import net.kasara.ts_multitools.client.SlimePullProperty;
import net.kasara.ts_multitools.client.option.ModKeyMappingsCommon;
import net.kasara.ts_multitools.client.render.block.PedestalRenderRegistry;
import net.kasara.ts_multitools.client.render.entity.SlimeArrowRenderer;
import net.kasara.ts_multitools.entity.SlimeArrowEntity;
import net.kasara.ts_multitools.network.ModPacketsCommon;
import net.kasara.ts_multitools.fabric.client.ModClientEvents;
import net.kasara.ts_multitools.fabric.client.option.ModKeyMappings;
import net.kasara.ts_multitools.fabric.entity.ModEntities;
import net.kasara.ts_multitools.fabric.network.ModPackets;

public class TSMultiToolsClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        // クライアント→サーバー送信ブリッジ(クライアント専用APIのためここで代入)
        ModPacketsCommon.SEND_TO_SERVER = ClientPlayNetworking::send;

        // S2Cパケット登録
        ModPackets.registerS2CPackets();

        // クライアントイベント登録
        ModClientEvents.register();

        // キーマッピング登録
        ModKeyMappings.register();
        ModKeyMappingsCommon.MODE_TOGGLE = ModKeyMappings.MODE_TOGGLE;

        // レンダリング登録
        registerRenderers();

        // 台座描画登録
        PedestalRenderRegistry.register();

        // スライムの弓の見た目で使う引き絞りの進み具合を登録
        Registry.register(BuiltInClientRegistries.RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE, SlimePullProperty.ID, SlimePullProperty.MAP_CODEC);
    }

    private void registerRenderers() {
        // スライム矢の描画登録
        EntityRendererProvider<SlimeArrowEntity> slimeArrow = SlimeArrowRenderer::new;
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.SLIME_ARROW), slimeArrow);

        // 登録完了ログを出力
        TSMultiTools.LOGGER.info("Registering addon Mod Renderers for "+ TokorotenSlimeAPI.getModId() +" (from " + TSMultiTools.MOD_ID + ")");
    }
}
