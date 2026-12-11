package io.github.connortron110.scplockdown.registration.holders;

import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.neoforged.neoforge.registries.DeferredBlock;
import org.apache.commons.lang3.tuple.Triple;

public class StairSlabWallTriple extends Triple<DeferredBlock<StairBlock>, DeferredBlock<SlabBlock>, DeferredBlock<WallBlock>> {

	private final DeferredBlock<StairBlock> stairs;
	private final DeferredBlock<SlabBlock> slab;
	private final DeferredBlock<WallBlock> wall;

	public StairSlabWallTriple(DeferredBlock<StairBlock> stairs, DeferredBlock<SlabBlock> slab, DeferredBlock<WallBlock> wall) {
		this.stairs = stairs;
		this.slab = slab;
		this.wall = wall;
	}


	public DeferredBlock<StairBlock> getStairs() {
		return stairs;
	}

	public DeferredBlock<SlabBlock> getSlab() {
		return slab;
	}

	public DeferredBlock<WallBlock> getWall() {
		return wall;
	}

	@Override
	public DeferredBlock<StairBlock> getLeft() {
		return getStairs();
	}

	@Override
	public DeferredBlock<SlabBlock> getMiddle() {
		return getSlab();
	}

	@Override
	public DeferredBlock<WallBlock> getRight() {
		return getWall();
	}
}
