
package magical.content;
import arc.func.*;
import arc.graphics.*;
import arc.graphics.Mesh;
import arc.graphics.VertexAttribute;
import arc.graphics.Gl;
import arc.math.*;
import arc.math.geom.*;
import arc.struct.*;
import arc.util.*;
import mindustry.content.Planets;
import mindustry.game.*;
import mindustry.graphics.*;
import mindustry.graphics.g3d.*;
import mindustry.graphics.g3d.PlanetGrid.*;
import mindustry.maps.planet.*;
import mindustry.type.*;
import mindustry.world.*;
import mindustry.world.meta.*;
import mindustry.world.blocks.environment.*;
import mindustry.world.Block;
import mindustry.Vars;
import magical.content.MLItems;
import magical.content.MLBlocks;
import magical.content.MLUnitTypes;
import magical.content.MLTechTree;
public class MLPlanets{
    public static Planet cecilia;
    public static void load(){
        cecilia = new Planet("cecilia", Planets.sun, 1f, 3){{
            generator = new SerpuloPlanetGenerator();
            meshLoader = () -> new MultiMesh(
                    new HexMesh(this, 6),
                    new CeciliaRingMesh(this)
            );
            cloudMeshLoader = () -> new MultiMesh(
                    new HexSkyMesh(this, 2, 0.15f, 0.14f, 5, Color.valueOf("97B5EDFF").a(0.75f), 2, 0.42f, 1f, 0.43f),
                    new HexSkyMesh(this, 3, 0.6f, 0.15f, 5, Color.valueOf("97B5EDFF").a(0.75f), 2, 0.42f, 1.2f, 0.45f)
            );
            launchCapacityMultiplier = 0f;
            sectorSeed = 1;
            tidalLock = false;
            alwaysUnlocked = true;
            clearSectorOnLose = true;
            showRtsAIRule = false;
            allowCampaignRules = true;
            allowLegacyLaunchPads = false;
            allowWaves = true;
            allowLaunchLoadout = false;
            visible = true;
            drawOrbit = true;
            accessible = true;
            hasAtmosphere = true;
            updateLighting = true;
            allowLaunchToNumbered = false;
            allowSectorInvasion = true;
            bloom = false;
            allowLaunchSchematics = true;
            iconColor = Color.valueOf("97B5EDFF");
            atmosphereColor = Color.valueOf("97B5EDFF");
            atmosphereRadIn = 0.02f;
            atmosphereRadOut = 0.3f;
            orbitRadius = 40;
            rotateTime = 3000;
            startSector = 1;
            landCloudColor = Pal.spore.cpy().a(0.5f);
            ruleSetter = rules -> {
                rules.hideBannedBlocks = true;
                for(Block block : Vars.content.blocks()){
                    Class<?> type = block.getClass();
                    while(type != null){
                        String name = type.getSimpleName();
                        if(name.equals("LaunchPad") || name.equals("LandingPad")){
                            rules.bannedBlocks.add(block);
                            break;
                        }
                        type = type.getSuperclass();
                    }
                }
            };
        }};
    }
    public static class CeciliaRingMesh extends PlanetMesh{
        private static final int segments = 192;
        private static final float tilt = 45f;
        private static final float innerRadius = 1.28f;
        private static final float outerRadius = 1.92f;
        private static final float[][] bands = {
                {1.28f, 1.40f},
                {1.45f, 1.65f},
                {1.69f, 1.78f},
                {1.82f, 1.92f}
        };
        private static final Color[] colors = {
                Color.valueOf("97B5EDFF"),
                Color.valueOf("97B5EDFF"),
                Color.valueOf("97B5EDFF"),
                Color.valueOf("97B5EDFF")
        };
        public CeciliaRingMesh(Planet planet){
            super(planet, buildRing(), Shaders.unlit);
        }
        private static Mesh buildRing(){
            int vertexCount = bands.length * (segments + 1) * 4;
            int indexCount = bands.length * segments * 12;
            Mesh mesh = new Mesh(true, vertexCount, indexCount, VertexAttribute.position3, VertexAttribute.color);
            float[] vertices = new float[vertexCount * 4];
            short[] indices = new short[indexCount];
            int vertex = 0;
            int index = 0;
            float sinTilt = Mathf.sinDeg(tilt);
            float cosTilt = Mathf.cosDeg(tilt);
            for(int band = 0; band < bands.length; band++){
                float inner = bands[band][0];
                float outer = bands[band][1];
                float color = colors[band].toFloatBits();
                for(int i = 0; i <= segments; i++){
                    float angle = Mathf.PI2 * i / segments;
                    float cos = Mathf.cos(angle);
                    float sin = Mathf.sin(angle);
                    float x1 = cos * inner;
                    float z1 = sin * inner;
                    float x2 = cos * outer;
                    float z2 = sin * outer;
                    float y1 = z1 * sinTilt;
                    float y2 = z2 * sinTilt;
                    float rz1 = z1 * cosTilt;
                    float rz2 = z2 * cosTilt;
                    vertices[vertex++] = x1;
                    vertices[vertex++] = y1;
                    vertices[vertex++] = rz1;
                    vertices[vertex++] = color;
                    vertices[vertex++] = x2;
                    vertices[vertex++] = y2;
                    vertices[vertex++] = rz2;
                    vertices[vertex++] = color;
                }
                if(band == bands.length - 1) continue;
            }
            int base = 0;
            for(int band = 0; band < bands.length; band++){
                int bandStart = band * (segments + 1) * 2;
                for(int i = 0; i < segments; i++){
                    int a = bandStart + i * 2;
                    int b = a + 1;
                    int c = a + 2;
                    int d = a + 3;
                    indices[index++] = (short)a;
                    indices[index++] = (short)b;
                    indices[index++] = (short)c;
                    indices[index++] = (short)c;
                    indices[index++] = (short)b;
                    indices[index++] = (short)d;
                    indices[index++] = (short)c;
                    indices[index++] = (short)b;
                    indices[index++] = (short)a;
                    indices[index++] = (short)d;
                    indices[index++] = (short)b;
                    indices[index++] = (short)c;
                }
            }
            mesh.setVertices(vertices);
            mesh.setIndices(indices);
            return mesh;
        }
    }
}