package com.elbakian.blockflow.rendering;

// отрисовка одного квадрата
public class Particle {
    private float x;
    private float y;
    private float speedX;
    private float speedY;
    private float life;
    private float fullLife;
    private float size;
    private int colorNumber;

    public Particle(float x, float y, float speedX, float speedY,
                    float life, float size, int colorNumber) {
        this.x = x;
        this.y = y;
        this.speedX = speedX;
        this.speedY = speedY;
        this.life = life;
        this.fullLife = life;
        this.size = size;
        this.colorNumber = colorNumber;
    }

    public void update(float delta) {
        x += speedX * delta;
        y += speedY * delta;
        speedY -= 80 * delta;
        life -= delta;
    }

    public boolean isAlive() {
        return life > 0;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public float getCurrentSize() {
        return size * life / fullLife;
    }

    public int getColorNumber() {
        return colorNumber;
    }
}
