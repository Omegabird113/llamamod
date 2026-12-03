package io.github.omegabird113.llamablocks.client.gui;

import net.neoforged.neoforge.client.network.ClientPacketDistributor;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.resources.Identifier;
import net.minecraft.network.chat.Component;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.Checkbox;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.GuiGraphicsExtractor;

import io.github.omegabird113.llamablocks.world.inventory.NetherbackpackguiMenu;
import io.github.omegabird113.llamablocks.procedures.IsThisBetaProcedureProcedure;
import io.github.omegabird113.llamablocks.procedures.IsAllowClearingBoxCheckedProcedure;
import io.github.omegabird113.llamablocks.network.NetherbackpackguiButtonMessage;
import io.github.omegabird113.llamablocks.init.LlamamodModScreens;

import com.mojang.blaze3d.platform.InputConstants;

public class NetherbackpackguiScreen extends AbstractContainerScreen<NetherbackpackguiMenu> implements LlamamodModScreens.ScreenAccessor {
	private final Level world;
	private final int x, y, z;
	private final Player entity;
	private boolean menuStateUpdateActive = false;
	private Checkbox allow_clearing;
	private Button button_x;
	private Button button_delete_items;
	private static final Identifier BACKGROUND = Identifier.parse("llamamod:textures/screens/netherbackpackgui.png");

	public NetherbackpackguiScreen(NetherbackpackguiMenu container, Inventory inventory, Component title) {
		super(container, inventory, title, 174, 190);
		this.world = container.world;
		this.x = container.x;
		this.y = container.y;
		this.z = container.z;
		this.entity = container.entity;
	}

	@Override
	public void updateMenuState(int elementType, String name, Object elementState) {
		menuStateUpdateActive = true;
		if (elementType == 1 && elementState instanceof Boolean logicState) {
			if (name.equals("allow_clearing")) {
				if (allow_clearing.selected() != logicState)
					allow_clearing.onPress(null);
			}
		}
		menuStateUpdateActive = false;
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractRenderState(guiGraphics, mouseX, mouseY, partialTicks);
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
		super.extractBackground(guiGraphics, mouseX, mouseY, partialTicks);
		guiGraphics.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, this.imageWidth, this.imageHeight);
	}

	@Override
	public boolean keyPressed(KeyEvent event) {
		int key = InputConstants.getKey(event).getValue();
		if (key == 256) {
			this.minecraft.player.closeContainer();
			return true;
		}
		return super.keyPressed(event);
	}

	@Override
	protected void extractLabels(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY) {
		guiGraphics.text(this.font, Component.translatable("gui.llamamod.netherbackpackgui.label_netherite_backpack"), 5, 5, -14477536, false);
		if (IsThisBetaProcedureProcedure.execute())
			guiGraphics.text(this.font, Component.translatable("gui.llamamod.netherbackpackgui.label_beta"), 89, -12, -65536, false);
	}

	@Override
	public void init() {
		super.init();
		button_x = Button.builder(Component.translatable("gui.llamamod.netherbackpackgui.button_x"), e -> {
			int x = NetherbackpackguiScreen.this.x;
			int y = NetherbackpackguiScreen.this.y;
			if (true) {
				ClientPacketDistributor.sendToServer(new NetherbackpackguiButtonMessage(0, x, y, z));
				NetherbackpackguiButtonMessage.handleButtonAction(entity, 0, x, y, z);
			}
		}).bounds(this.leftPos + 144, this.topPos + -21, 30, 20).build();
		this.addRenderableWidget(button_x);
		button_delete_items = Button.builder(Component.translatable("gui.llamamod.netherbackpackgui.button_delete_items"), e -> {
			int x = NetherbackpackguiScreen.this.x;
			int y = NetherbackpackguiScreen.this.y;
			if (IsAllowClearingBoxCheckedProcedure.execute(entity)) {
				ClientPacketDistributor.sendToServer(new NetherbackpackguiButtonMessage(1, x, y, z));
				NetherbackpackguiButtonMessage.handleButtonAction(entity, 1, x, y, z);
			}
		}).bounds(this.leftPos + 0, this.topPos + -21, 87, 20).build();
		this.addRenderableWidget(button_delete_items);
		allow_clearing = Checkbox.builder(Component.translatable("gui.llamamod.netherbackpackgui.allow_clearing"), this.font).pos(this.leftPos + 0, this.topPos + 191).onValueChange((checkbox, value) -> {
			if (!menuStateUpdateActive)
				menu.sendMenuStateUpdate(entity, 1, "allow_clearing", value, false);
		}).build();
		this.addRenderableWidget(allow_clearing);
	}

	@Override
	protected void containerTick() {
		super.containerTick();
		this.button_delete_items.visible = IsAllowClearingBoxCheckedProcedure.execute(entity);
	}
}