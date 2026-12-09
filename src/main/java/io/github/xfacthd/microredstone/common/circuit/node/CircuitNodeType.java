package io.github.xfacthd.microredstone.common.circuit.node;

import com.mojang.serialization.MapCodec;
import io.github.xfacthd.microredstone.common.circuit.node.base.CircuitNode;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;

public record CircuitNodeType<T extends CircuitNode>(MapCodec<T> codec, StreamCodec<? super RegistryFriendlyByteBuf, T> streamCodec) { }
