package magical.content;

import arc.struct.*;
import mindustry.content.*;
import mindustry.ctype.UnlockableContent;
import mindustry.game.Objectives.*;
import static mindustry.content.TechTree.*;
import mindustry.type.ItemStack;
import mindustry.content.Planets;
import arc.struct.Seq;
import mindustry.game.Objectives;
import mindustry.content.SectorPresets;
import mindustry.game.Objectives.SectorComplete;
import mindustry.game.Objectives.OnSector;

import magical.content.MLItems;
import magical.content.MLBlocks;
import magical.content.MLUnitTypes;
import magical.content.MLPlanets;

public class MLTechTree {
    public static TechNode context = null;
    public static void load() {
        MLPlanets.cecilia.techTree = Planets.serpulo.techTree;
        TechNode root = nodeRoot("cecilia", MLBlocks.baseCore, () -> {
           //基础科技
            nodeProduce(MLItems.phantomSteel, () -> {
                nodeProduce(MLLiquids.PhantomSteelSolution, () -> {
                        });
                nodeProduce(MLItems.phantomTitaniumSteel, () -> {
                    nodeProduce(MLItems.logicChip, () -> {
                    });
                });
                    nodeProduce(MLItems.mysticCrystal, () -> {
                    });
            });
            /*幻钢传送带*/node(MLBlocks.phantomSteelConveyor, Seq.with(new OnSector(MLSectorPresets.LandingZone)), () -> {
                /*幻钢液体桥*/node(MLBlocks.PhantomSteelLiquidBridge, () -> {
                        });
                /*幻钛钢传送带*/node(MLBlocks.phantomTitaniumSteelConveyor, () -> {
                        });
                      /*幻钢装卸器*/node(MLBlocks.phantomSteelUnloader, () -> {
                              });
                /*幻钢连接器*/node(MLBlocks.phantomSteeljunction, () -> {
                });
                /*幻钢带桥*/node(MLBlocks.phantomSteelBridge, () -> {

                });
            });
            /*幻钢节点*/node(MLBlocks.phantomSteelPowerNode, Seq.with(new OnSector(MLSectorPresets.LandingZone)), () -> {
                /*燃能发电机*/node(MLBlocks.fuelPoweredGenerator, () -> {
                        });
                /*幻钛钢节点*/node(MLBlocks.phantomTitaniumSteelPowerNode, () -> {
                    /*玄晶电池*/node(MLBlocks.mysticCrystalBattery, () -> {

                    });
                        });
                    });
            /*幻钢钻*/node(MLBlocks.phantomSteelDrill, () -> {
                    });
            /*电戈*/node(MLBlocks.electroge, Seq.with(new OnSector(MLSectorPresets.LandingZone)), () -> {
                /*裂光*/node(MLBlocks.Birefringence, Seq.with(new SectorComplete(MLSectorPresets.LandingZone)), () -> {
                        });
            });
       /*激沅*/node(MLBlocks.excitedYuan, Seq.with(new OnSector(MLSectorPresets.LandingZone)), () -> {
                /*晶棱*/node(MLBlocks.excitedYuan, Seq.with(new OnSector(MLSectorPresets.DeepSecludedJungle)), () -> {
                        });
            /*流冲*/node(MLBlocks.fluvialErosion, Seq.with(new SectorComplete(MLSectorPresets.LandingZone)), ()-> {
                    /*狱火*/node(MLBlocks.Hellfire, Seq.with(new SectorComplete(MLSectorPresets.DeepSecludedJungle)), ()-> {

                    });
                });
            });
            /*基础制造厂*/node(MLBlocks.BasicManufacturingPlant, Seq.with(new OnSector(MLSectorPresets.LandingZone)), () -> {
                /*微雨*/node(MLUnitTypes.drizzle, Seq.with(new Objectives.Research(MLBlocks.BasicManufacturingPlant), new SectorComplete(MLSectorPresets.LandingZone)), () -> {
                    /*细雨*/node(MLUnitTypes.Drizzle, Seq.with(new Objectives.Research(MLBlocks.curvatureEvolutionPod), new SectorComplete(MLSectorPresets.LandingZone)), () -> {
                        /*透雨*/node(MLUnitTypes.drizzlingRain, Seq.with(new Objectives.Research(MLBlocks.quantumFactory), new SectorComplete(MLSectorPresets.LandingZone)), () -> {

                        });
                    });
                        });
                /*微风*/node(MLUnitTypes.Breeze, Seq.with(new Objectives.Research(MLBlocks.BasicManufacturingPlant), new SectorComplete(MLSectorPresets.FrozenWinterValley)), () -> {
                    /*斜风*/node(MLUnitTypes.SlantingWind, Seq.with(new Objectives.Research(MLBlocks.curvatureEvolutionPod)), () -> {
                        /*狂风*/node(MLUnitTypes.Gale, Seq.with(new Objectives.Research(MLBlocks.quantumFactory)), () -> {

                        });
                    });
                        });
                /*静水*/node(MLUnitTypes.StillWater, Seq.with(new Objectives.Research(MLBlocks.BasicManufacturingPlant), new SectorComplete(MLSectorPresets.DeepSecludedJungle)), () -> {
                    /*涟漪*/node(MLUnitTypes.ripple, Seq.with(new Objectives.Research(MLBlocks.curvatureEvolutionPod)), () -> {
                        /*湍流*/node(MLUnitTypes.Turbulence, Seq.with(new Objectives.Research(MLBlocks.quantumFactory)), () -> {

                        });
                    });
                });
            /*曲率进化舱*/node(MLBlocks.curvatureEvolutionPod, () -> {
                /*量子制造厂*/node(MLBlocks.quantumFactory, Seq.with(new SectorComplete(MLSectorPresets.LandingZone)), () -> {

                });
                    });
            });
            /*幻钢压缩机*/node(MLBlocks.phantomSteelCompressor, Seq.with(new OnSector(MLSectorPresets.LandingZone)), () -> {
                /*幻钢电压机*/node(MLBlocks.phantomSteelVoltageMachine, Seq.with(new SectorComplete(MLSectorPresets.LandingZone)), () -> {
                    /*幻钛钢熔炼机*/node(MLBlocks.phantomTitaniumSteelCompressor, () -> {
                    });
                        /*玄晶混制机*/node(MLBlocks.xuanCrystalManufacturingMachine, () -> {
                             });
                       });
                    });
            /*幻钢墙*/node(MLBlocks.phantomSteelWall, Seq.with(new OnSector(MLSectorPresets.LandingZone)), () -> {
                /*大幻钢墙*/node(MLBlocks.largePhantomSteelWall, () -> {
                    /*幻钛钢墙*/node(MLBlocks.phantomTitaniumSteelWall, () -> {
                        /*大幻钛钢墙*/node(MLBlocks.largePhantomTitaniumSteelWall, () -> {
                        });
                            /*联合墙*/node(MLBlocks.adaptiveWall, Seq.with(new SectorComplete(MLSectorPresets.DeepSecludedJungle)), () -> {
                                /*大联合墙*/node(MLBlocks.largeAdaptiveWall, () -> {
                            });
                        });
                    });
                });
            });
            //进阶科技
            /*基站核心*/node(MLBlocks.baseStationCore, Seq.with(new OnSector(MLSectorPresets.FrozenWinterValley)), () -> {
                nodeProduce(MLItems.wingedStone, () -> {
                  nodeProduce(MLItems.acrylic, () -> {
                    nodeProduce(MLItems.arrayChip, () -> {
                    });
                });
            });
                /*大塑钢*/node(MLBlocks.LargePlastaniumCompressor, Seq.with(new SectorComplete(MLSectorPresets.CrossIceValley)), () -> {
                        });
                /*芯片制造机*/node(MLBlocks.chipMachine, Seq.with(new OnSector(MLSectorPresets.CrossIceValley)), () -> {
                /*翼石冲压机*/node(MLBlocks.WingStonePunchingMachine, () -> {
                    /*钢化玻璃强化器*/node(MLBlocks.metaglassBooster, () -> {
                        });
                    });
                });
                /*星港造舰中心*/node(MLBlocks.starHarborShipbuildingCenter, Seq.with(new SectorComplete(MLSectorPresets.CrossIceValley)), () -> {

                    /*构造器*/node(MLBlocks.Constructor, () -> {

                                /*解构器*/node(MLBlocks.Deconstructor, () -> {

                                });
                            });

                    /*星芒*/node(MLUnitTypes.Starlight, Seq.with(new SectorComplete(MLSectorPresets.CrossIceValley)), () -> {
                        /*箐霄*/node(MLUnitTypes.Qingxiao, () -> {
                        });
                    /*天顶*/node(MLUnitTypes.Zenith, () -> {
                    });
                   });
                });
                /*幻晶*/node(MLBlocks.PhantomCrystal, Seq.with(new OnSector(MLSectorPresets.CrossIceValley)), () -> {
                            /*光降*/node(MLBlocks.LightDescends, Seq.with(new SectorComplete(MLSectorPresets.CrossIceValley)), () -> {
                                /*雷恒*/node(MLBlocks.LeiHeng, () -> {
                                    /*雷云*/node(MLBlocks.Thundercloud, Seq.with(new OnSector(MLSectorPresets.BlackTortoiseFortress)), () -> {
                                /*幽影*/node(MLBlocks.Shadow, () -> {
                                });
                                    });
                                });
                                /*星云*/node(MLBlocks.Nebula, Seq.with(new SectorComplete(MLSectorPresets.CrossIceValley)), () -> {

                                    /*破军*/node(MLBlocks.BreakingArmy, Seq.with(new OnSector(MLSectorPresets.BlackTortoiseFortress)), () -> {
                            /*折光*/node(MLBlocks.Refraction, () -> {

                                });
                            });
                                });
                            });
                        });
            /*翼石墙*/node(MLBlocks.wingWall, Seq.with(new SectorComplete(MLSectorPresets.CrossIceValley)), () -> {
                /*大翼石墙*/node(MLBlocks.LargeWingWall, () -> {
                   });
                });
                /*电磁裂变炉*/node(MLBlocks.ElectromagneticFissionReactor, Seq.with(new SectorComplete(MLSectorPresets.CrossIceValley)), () -> {

                });
                /*兵戈*/node(MLUnitTypes.war, Seq.with(new Objectives.Research(MLBlocks.BasicManufacturingPlant), new SectorComplete(MLSectorPresets.CrossIceValley)), () -> {
                    /*烽火*/node(MLUnitTypes.BeaconFire, Seq.with(new Objectives.Research(MLBlocks.curvatureEvolutionPod)), () -> {
                        /*战乱*/node(MLUnitTypes.War, Seq.with(new Objectives.Research(MLBlocks.quantumFactory)), () -> {

                        });
                    });
                });
                /*流火*/node(MLUnitTypes.BlazingFire, Seq.with(new Objectives.Research(MLBlocks.BasicManufacturingPlant)), () -> {
                    /*荧辉*/node(MLUnitTypes.glow, Seq.with(new Objectives.Research(MLBlocks.curvatureEvolutionPod)), () -> {
                        /*激耀*/node(MLUnitTypes.blazing, Seq.with(new Objectives.Research(MLBlocks.quantumFactory)), () -> {

                        });
                    });
                });
                /*驱暗*/node(MLUnitTypes.ExpelDarkness, Seq.with(new Objectives.Research(MLBlocks.BasicManufacturingPlant), new SectorComplete(MLSectorPresets.BlackTortoiseFortress)), () -> {
                    /*逐光*/node(MLUnitTypes.ChasingLight, Seq.with(new Objectives.Research(MLBlocks.curvatureEvolutionPod)), () -> {
                        /*启明*/node(MLUnitTypes.Dawn, Seq.with(new Objectives.Research(MLBlocks.quantumFactory)), () -> {

                        });
                    });
                });
                /*终端核心*/node(MLBlocks.TerminalCore, () -> {
                    nodeProduce(MLItems.mysticSteel, () -> {
                        nodeProduce(MLItems.wingedMetal, () -> {
                        });
                           nodeProduce(MLItems.fluorescentFeatherStone, () -> {

                           });
                               nodeProduce(MLItems.phantomLuminousAlloy, () -> {

                                        });
                                });
                    /*荧羽反应堆*/node(MLBlocks.LumifeatherReactor, () -> {

                            });
                    /*玄钢传送带*/node(MLBlocks.XuansteelConveyor, () -> {
                        /*荧羽传送带*/node(MLBlocks.GlowingFeatherConveyor, () -> {
                                });
                        /*荧羽桥*/node(MLBlocks.GlowFeatherBridge, () -> {
                        });
                    });
                    /*荧羽钻头*/node(MLBlocks.FluorescentFeatherDrill, () -> {
                            });
                    /*弹雨*/node(MLBlocks.BulletsRain, () -> {
                        /*曙光*/node(MLBlocks.DawN, () -> {
                                });
                        /*罗灵*/node(MLBlocks.LuoLing, () -> {
                    /*星辰*/node(MLBlocks.Stars, () -> {
                                /*沧龙*/node(MLBlocks.Mosasaurus, () -> {

                                });
                            });
                        });
                        /*寻天*/node(MLBlocks.SeekingSky, () -> {
                        });
                    });
                    /*幻钢焚烧机*/node(MLBlocks.PhantomSteelIncinerator, () -> {
                        /*大型相织布编织器*/node(MLBlocks.LargePhaseWeaver, () -> {
                                });
                        /*大型巨浪合金冶炼厂*/node(MLBlocks.LargeSurgeSmelter, () -> {
                                });
                        /*玄钢混制机*/node(MLBlocks.XuansteelMixer, () -> {
                            /*翼精金属合成器*/node(MLBlocks.WingEssenceMetalSynthesizer, () -> {
                            });
                            /*荧羽石反应器*/node(MLBlocks.LuminFeatherStoneReactor, () -> {
                            });
                            /*幻荧合金组合器*/node(MLBlocks.PhantomGlowAlloyCombiner, () -> {
                            });
                        });
                    });
                    /*玄钢墙*/node(MLBlocks.MysticSteelWall, () -> {
                        /*幻荧墙*/node(MLBlocks.PhantomGlowWall, () -> {
                            /*大幻荧墙*/node(MLBlocks.LargePhantomGlowWall, () -> {

                            });
                        });
                        /*大玄钢墙*/node(MLBlocks.LargeMysticSteelWall, () -> {

                        });
                    });
                    /*太虚构装核心*/node(MLBlocks.PretendingCore, () -> {
                        /*冷雨*/node(MLUnitTypes.ColdRain, () -> {
                            /*讨伐*/node(MLUnitTypes.CrusadeAgainst, () -> {
                                /*帝军*/node(MLUnitTypes.ImperialArmy, () -> {

                                });
                                    });
                            /*暴雨*/node(MLUnitTypes.HeavyRain, () -> {

                            });
                                });
                        /*暴风*/node(MLUnitTypes.Storm, () -> {
                            /*烬燃*/node(MLUnitTypes.Ember, () -> {
                                /*烬燃*/node(MLUnitTypes.BlazingSplendor, () -> {

                                });
                            });
                            /*飓风*/node(MLUnitTypes.Hurricane, () -> {

                            });
                                });
                        /*骇浪*/node(MLUnitTypes.TerrifyingWaves, () -> {
                            /*流阳*/node(MLUnitTypes.FlowingSun, () -> {
                                /*华璨*/node(MLUnitTypes.SplendidBrilliant, () -> {

                                });
                                    });
                            /*苦海*/node(MLUnitTypes.SeaSuffering, () -> {

                            });
                                });
                        /*通用装配升级厂*/node(MLBlocks.GeneralAssemblyUpgrade, () -> {
                            /*恒晖*/node(MLUnitTypes.ConstantGlow, () -> {
                            });
                            /*破锋*/node(MLUnitTypes.BrokenEdge, () -> {
                            });
                                /*天枢*/node(MLUnitTypes.Tianshu, () -> {
                                    });
                            /*青叶*/node(MLUnitTypes.Aoba, () -> {
                                /*天衍*/node(MLUnitTypes.SkyRise, () -> {
                                        });
                                /*月涌*/node(MLUnitTypes.MoonRise, () -> {

                                    /*星空*/node(MLUnitTypes.StarrySky, () -> {
                                        /*LiYao*/node(MLUnitTypes.LiYao, () -> {
                                        });
                                    });
                                });
                            });

                        });
                    });
                    /*回溯投影仪*/node(MLBlocks.RetroProjector, () -> {
                        /*幻象投影仪*/node(MLBlocks.HologramProjector, () -> {

                        });
                    });
                    /*终焉核心*/node(MLBlocks.EndCore, () -> {
                        nodeProduce(MLItems.crystallineCarbon, () -> {
                            nodeProduce(MLItems.nanoEnergyThread, () -> {
                                nodeProduce(MLItems.nanoCarbonAlloy, () -> {

                                });
                            });
                                });
                        /*纳晶聚变反应堆*/node(MLBlocks.NanoCrystalFusionReactor, () -> {
                        });
                        /*全域超速仪*/node(MLBlocks.GlobalOverdriveProjector, () -> {
                        });
                        /*煤幻溶机*/node(MLBlocks.CoalMeltingMachine, () -> {
                            /*纳米丝织机*/node(MLBlocks.NanofiberLoom, () -> {
                                /*纳米碳合金组合器*/node(MLBlocks.NanoCarbonAlloyCombiner, () -> {

                                });
                            });
                                });
                        /*争锋*/node(MLBlocks.Compete, () -> {
                            /*星落*/node(MLBlocks.FallingStar, () -> {
                            });
                            /*耀世*/node(MLBlocks.BrilliantWorld, () -> {

                            });
                                });
                        /*纳米碳合金墙*/node(MLBlocks.NanoCarbonAlloyWall, () -> {

                                });
                        /*高级通用装配升级厂*/node(MLBlocks.AdvancedGeneralAssemblyUpgradeFactory, () -> {
                            /*狂雨*/node(MLUnitTypes.TorrentialRain, () -> {
                                /*统战*/node(MLUnitTypes.UnitedFront, () -> {
                                });
                            });
                            /*罡风*/node(MLUnitTypes.GAle, () -> {
                                /*煌星*/node(MLUnitTypes.BrightStar, () -> {

                                });
                            });
                            /*沧溟*/node(MLUnitTypes.VastOcean, () -> {
                                /*辉耀*/node(MLUnitTypes.Radiance, () -> {

                                });
                            });
                            /*星河*/node(MLUnitTypes.MilkyWay, () -> {
                                /*寰宇*/node(MLUnitTypes.TheWorld, () -> {

                                });
                            });
                        });

                    });
                });
            });
            /*降落区*/node(MLSectorPresets.LandingZone, Seq.with(new SectorComplete(SectorPresets.planetaryTerminal)), () -> {
                /*深幽丛林*/node(MLSectorPresets.DeepSecludedJungle, Seq.with(new SectorComplete(MLSectorPresets.LandingZone)), () -> {
                    /*凛冬冰谷*/node(MLSectorPresets.FrozenWinterValley, Seq.with(new SectorComplete(MLSectorPresets.DeepSecludedJungle)), () -> {
                        /*交叉冰谷*/node(MLSectorPresets.CrossIceValley, Seq.with(new SectorComplete(MLSectorPresets.FrozenWinterValley)), () -> {

                        });
                    });
                });
            });
                 });
        root.children.addAll(Planets.serpulo.techTree.children);
        MLPlanets.cecilia.techTree = root;
        Planets.serpulo.techTree = root;
        //Planets.serpulo.techTree.children.addAll(root.children);
    }
}
