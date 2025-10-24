package com.dorsu.mediasuite;
public abstract class RendererDecorator implements Renderer { protected Renderer wrapped; public RendererDecorator(Renderer wrapped) { this.wrapped = wrapped; } }