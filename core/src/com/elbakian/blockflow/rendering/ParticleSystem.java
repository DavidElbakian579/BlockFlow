package com.elbakian.blockflow.rendering;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// Создает, рисует, обновляет квадратные частицы.
public class ParticleSystem {
    private List<Particle> particles;
    private Random random;

    public ParticleSystem() {
        particles = new ArrayList<Particle>();
        random = new Random();
    }

    public void createBurst(float x, float y, boolean lineCleared) {
        int count = lineCleared ? 32 : 7;
        for (int index = 0; index < count; index++) {
            double angle = random.nextDouble() * Math.PI * 2;
            float speed = lineCleared ? 90 + random.nextFloat() * 150
                : 50 + random.nextFloat() * 70;
            float speedX = (float) Math.cos(angle) * speed;
            float speedY = (float) Math.sin(angle) * speed;
            float life = 0.35f + random.nextFloat() * 0.35f;
            float size = 8 + random.nextFloat() * 10;
            particles.add(new Particle(
                x, y, speedX, speedY, life, size, random.nextInt(3)
            ));
        }
    }

    public void update(float delta) {
        // нужен для безопасного удаления элементов из списка
        for (int index = particles.size() - 1; index >= 0; index--) {
            Particle particle = particles.get(index);
            particle.update(delta);
            if (!particle.isAlive()) particles.remove(index);
        }
    }

    public void draw(ShapeRenderer renderer) {
        for (Particle particle : particles) {
            setColor(renderer, particle.getColorNumber());
            float size = particle.getCurrentSize();
            renderer.rect(
                particle.getX() - size / 2,
                particle.getY() - size / 2,
                size,
                size
            );
        }
    }

    private void setColor(ShapeRenderer renderer, int colorNumber) {
        if (colorNumber == 0) renderer.setColor(0.20f, 0.78f, 0.82f, 1);
        else if (colorNumber == 1) renderer.setColor(0.55f, 0.38f, 0.92f, 1);
        else renderer.setColor(0.98f, 0.60f, 0.22f, 1);
    }
}
