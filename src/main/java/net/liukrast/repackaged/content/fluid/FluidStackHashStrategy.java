package net.liukrast.repackaged.content.fluid;

import it.unimi.dsi.fastutil.Hash;
import net.minecraftforge.fluids.FluidStack;

import java.util.Objects;

public final class FluidStackHashStrategy implements Hash.Strategy<FluidStack> {
    public static final FluidStackHashStrategy TYPE_AND_TAG = new FluidStackHashStrategy();

    private FluidStackHashStrategy() {}

    @Override
    public int hashCode(FluidStack stack) {
        if(stack == null) return 0;
        return 31 * stack.getFluid().hashCode() + Objects.hashCode(stack.getTag());
    }

    @Override
    public boolean equals(FluidStack a, FluidStack b) {
        if(a == b) return true;
        if(a == null || b == null) return false;
        return a.isEmpty() == b.isEmpty() && a.isFluidEqual(b);
    }
}
