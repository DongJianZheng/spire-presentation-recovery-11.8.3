package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.AppException;
import com.spire.presentation.AudioCD;
import com.spire.presentation.AudioPlayMode;
import com.spire.presentation.AudioVolumeType;
import com.spire.presentation.ClickHyperlink;
import com.spire.presentation.DocumentEditException;
import com.spire.presentation.IAudio;
import com.spire.presentation.IAudioData;
import com.spire.presentation.ShapeCollection;
import com.spire.presentation.SlidePicture;
import com.spire.presentation.TriState;
import com.spire.presentation.collections.AnimationEffectCollection;
import com.spire.presentation.drawing.animation.AnimationEffect;
import com.spire.presentation.drawing.animation.AnimationEffectSubtype;
import com.spire.presentation.drawing.animation.AnimationEffectType;
import com.spire.presentation.drawing.animation.AnimationTriggerType;
import com.spire.presentation.drawing.timeline.TimeNode;
import com.spire.presentation.drawing.timeline.TimeNodeAudioEx;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprhjca extends SlidePicture implements IAudio {
   private float spr_u2013_;
   private static final String spr_uFEFF__u2014_ = "{DAA4B4D4-6D71-4841-9C94-3DE7FCFB9230}";
   public static final String spr_u00AC_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/image";
   private float spr_uFE3B_;
   public sprjsca spr_u203B_;
   public static final String spr_u00A7_ = "http://schemas.microsoft.com/office/2007/relationships/media";
   public sprfrca spr_u2046_;
   public static float[] spr_u2122_;
   public boolean spr_u2021_;
   private float spr_u2022_;
   public static sprvqz spr_u00AE_;
   private float spr_u00A9_;
   public AudioPlayMode spr_u2019_;
   public static final String spr_u00B6_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/audio";
   public boolean spr_u201C_;
   public AudioVolumeType spr_u2018_;
   private AudioCD spr_u2020_;
   private boolean spr_u2026_;
   public String spr_u203C_;
   public static String[] spr_u201D_;
   public String spr_u2031_ = "";

   @Override
   public float getFadeInDuration() {
      return this.spr_u2013_;
   }

   public void spr_uFE34__u2158_(com.spire.presentation.packages.sprmy arg0) throws java.lang.Exception {
      com.spire.presentation.ActiveSlide recoveredValue0 = ((com.spire.presentation.packages.sprhjca)(this)).getSlide();
      com.spire.presentation.packages.sprbyq recoveredValue1 = ((com.spire.presentation.ActiveSlide)(recoveredValue0)).spr_u2042_;
      com.spire.presentation.drawing.timeline.TimeNodes recoveredValue2 = ((com.spire.presentation.packages.sprbyq)(recoveredValue1)).spr_u253D__u2539_();
      com.spire.presentation.drawing.timeline.TimeNode[] recoveredValue3 = com.spire.presentation.drawing.timeline.TimeNode.spr_u2153__u2539_((com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue2), (com.spire.presentation.Shape)(this));
      com.spire.presentation.drawing.timeline.TimeNode[] recoveredValue4 = recoveredValue3;
      java.lang.Object recoveredValue5 = null;
      com.spire.presentation.AudioPlayMode recoveredValue6 = com.spire.presentation.AudioPlayMode.MIXED;
      ((com.spire.presentation.packages.sprhjca)(this)).spr_u2019_ = recoveredValue6;
      com.spire.presentation.drawing.timeline.TimeNode[] recoveredValue7 = recoveredValue4;
      int recoveredValue8 = recoveredValue4.length;
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = 0;
      com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue11 = (com.spire.presentation.drawing.timeline.TimeNodeAudioEx)((com.spire.presentation.drawing.timeline.TimeNodeAudioEx)(recoveredValue5));
      int recoveredValue12 = (int)(recoveredValue10);
      int recoveredValue13 = (int)(0);
      looprecoveredValue14: while (true) {
         if (recoveredValue13 >= recoveredValue9) {
            com.spire.presentation.packages.sprwvn recoveredValue16 = new com.spire.presentation.packages.sprwvn();
            com.spire.presentation.packages.sprwvn recoveredValue17 = recoveredValue16;
            com.spire.presentation.ActiveSlide recoveredValue18 = ((com.spire.presentation.packages.sprhjca)(this)).getSlide();
            com.spire.presentation.drawing.animation.TimeLine recoveredValue19 = ((com.spire.presentation.ActiveSlide)(recoveredValue18)).getTimeline();
            com.spire.presentation.drawing.animation.SequenceCollection recoveredValue20 = ((com.spire.presentation.drawing.animation.TimeLine)(recoveredValue19)).getInteractiveSequences();
            java.util.Iterator recoveredValue21 = ((java.lang.Iterable)(recoveredValue20)).iterator();
            java.util.Iterator recoveredValue22 = recoveredValue21;
            looprecoveredValue23: while (true) {
               boolean recoveredValue24 = ((java.util.Iterator)(recoveredValue22)).hasNext();
               if ((recoveredValue24 ? 1 : 0) == 0) {
                  com.spire.presentation.ActiveSlide recoveredValue25 = ((com.spire.presentation.packages.sprhjca)(this)).getSlide();
                  com.spire.presentation.drawing.animation.TimeLine recoveredValue26 = ((com.spire.presentation.ActiveSlide)(recoveredValue25)).getTimeline();
                  com.spire.presentation.collections.AnimationEffectCollection recoveredValue27 = ((com.spire.presentation.drawing.animation.TimeLine)(recoveredValue26)).getMainSequence();
                  com.spire.presentation.packages.sprwvn recoveredValue28 = ((com.spire.presentation.collections.AnimationEffectCollection)(recoveredValue27)).spr_u2529__u3020_((com.spire.presentation.IShape)(this));
                  com.spire.presentation.packages.sprwvn recoveredValue29 = recoveredValue28;
                  int recoveredValue30 = ((com.spire.presentation.packages.sprwvn)(recoveredValue28)).size();
                  if (recoveredValue30 != 1) {
                     int recoveredValue31 = ((com.spire.presentation.packages.sprwvn)(recoveredValue17)).size();
                     if (recoveredValue31 != 1) {
                        if (recoveredValue11 != null) {
                           com.spire.presentation.packages.spragp recoveredValue32 = (com.spire.presentation.packages.spragp)((java.lang.Object)(arg0));
                           super.spr_u2551__u253F_((com.spire.presentation.packages.spragp)(recoveredValue32));
                           return;
                        } else {
                           com.spire.presentation.AudioVolumeType recoveredValue33 = com.spire.presentation.AudioVolumeType.MIXED;
                           ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue33;
                           com.spire.presentation.packages.spragp recoveredValue34 = (com.spire.presentation.packages.spragp)((java.lang.Object)(arg0));
                           super.spr_u2551__u253F_((com.spire.presentation.packages.spragp)(recoveredValue34));
                           return;
                        }
                     } else {
                        com.spire.presentation.AudioPlayMode recoveredValue35 = com.spire.presentation.AudioPlayMode.ON_CLICK;
                        ((com.spire.presentation.packages.sprhjca)(this)).spr_u2019_ = recoveredValue35;
                        if (recoveredValue11 != null) {
                           com.spire.presentation.packages.spragp recoveredValue36 = (com.spire.presentation.packages.spragp)((java.lang.Object)(arg0));
                           super.spr_u2551__u253F_((com.spire.presentation.packages.spragp)(recoveredValue36));
                           return;
                        } else {
                           com.spire.presentation.AudioVolumeType recoveredValue37 = com.spire.presentation.AudioVolumeType.MIXED;
                           ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue37;
                           com.spire.presentation.packages.spragp recoveredValue38 = (com.spire.presentation.packages.spragp)((java.lang.Object)(arg0));
                           super.spr_u2551__u253F_((com.spire.presentation.packages.spragp)(recoveredValue38));
                           return;
                        }
                     }
                  } else {
                     int recoveredValue39 = ((com.spire.presentation.packages.sprwvn)(recoveredValue17)).size();
                     if (recoveredValue39 != 0) {
                        int recoveredValue40 = ((com.spire.presentation.packages.sprwvn)(recoveredValue17)).size();
                        if (recoveredValue40 != 1) {
                           if (recoveredValue11 != null) {
                              com.spire.presentation.packages.spragp recoveredValue41 = (com.spire.presentation.packages.spragp)((java.lang.Object)(arg0));
                              super.spr_u2551__u253F_((com.spire.presentation.packages.spragp)(recoveredValue41));
                              return;
                           } else {
                              com.spire.presentation.AudioVolumeType recoveredValue42 = com.spire.presentation.AudioVolumeType.MIXED;
                              ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue42;
                              com.spire.presentation.packages.spragp recoveredValue43 = (com.spire.presentation.packages.spragp)((java.lang.Object)(arg0));
                              super.spr_u2551__u253F_((com.spire.presentation.packages.spragp)(recoveredValue43));
                              return;
                           }
                        } else {
                           com.spire.presentation.AudioPlayMode recoveredValue44 = com.spire.presentation.AudioPlayMode.ON_CLICK;
                           ((com.spire.presentation.packages.sprhjca)(this)).spr_u2019_ = recoveredValue44;
                           if (recoveredValue11 != null) {
                              com.spire.presentation.packages.spragp recoveredValue45 = (com.spire.presentation.packages.spragp)((java.lang.Object)(arg0));
                              super.spr_u2551__u253F_((com.spire.presentation.packages.spragp)(recoveredValue45));
                              return;
                           } else {
                              com.spire.presentation.AudioVolumeType recoveredValue46 = com.spire.presentation.AudioVolumeType.MIXED;
                              ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue46;
                              com.spire.presentation.packages.spragp recoveredValue47 = (com.spire.presentation.packages.spragp)((java.lang.Object)(arg0));
                              super.spr_u2551__u253F_((com.spire.presentation.packages.spragp)(recoveredValue47));
                              return;
                           }
                        }
                     } else {
                        if (recoveredValue11 == null) {
                           com.spire.presentation.AudioPlayMode recoveredValue48 = com.spire.presentation.AudioPlayMode.AUTO;
                           ((com.spire.presentation.packages.sprhjca)(this)).spr_u2019_ = recoveredValue48;
                           int recoveredValue49 = ((com.spire.presentation.packages.sprwvn)(recoveredValue17)).size();
                           if (recoveredValue49 != 1) {
                              if (recoveredValue11 != null) {
                                 com.spire.presentation.packages.spragp recoveredValue50 = (com.spire.presentation.packages.spragp)((java.lang.Object)(arg0));
                                 super.spr_u2551__u253F_((com.spire.presentation.packages.spragp)(recoveredValue50));
                                 return;
                              } else {
                                 com.spire.presentation.AudioVolumeType recoveredValue51 = com.spire.presentation.AudioVolumeType.MIXED;
                                 ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue51;
                                 com.spire.presentation.packages.spragp recoveredValue52 = (com.spire.presentation.packages.spragp)((java.lang.Object)(arg0));
                                 super.spr_u2551__u253F_((com.spire.presentation.packages.spragp)(recoveredValue52));
                                 return;
                              }
                           } else {
                              com.spire.presentation.AudioPlayMode recoveredValue53 = com.spire.presentation.AudioPlayMode.ON_CLICK;
                              ((com.spire.presentation.packages.sprhjca)(this)).spr_u2019_ = recoveredValue53;
                              if (recoveredValue11 != null) {
                                 com.spire.presentation.packages.spragp recoveredValue54 = (com.spire.presentation.packages.spragp)((java.lang.Object)(arg0));
                                 super.spr_u2551__u253F_((com.spire.presentation.packages.spragp)(recoveredValue54));
                                 return;
                              } else {
                                 com.spire.presentation.AudioVolumeType recoveredValue55 = com.spire.presentation.AudioVolumeType.MIXED;
                                 ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue55;
                                 com.spire.presentation.packages.spragp recoveredValue56 = (com.spire.presentation.packages.spragp)((java.lang.Object)(arg0));
                                 super.spr_u2551__u253F_((com.spire.presentation.packages.spragp)(recoveredValue56));
                                 return;
                              }
                           }
                        } else {
                           long recoveredValue57 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue11)).spr_u2031_;
                           long recoveredValue58 = (recoveredValue57 & 4294967295L);
                           int recoveredValue59 = (recoveredValue58 > 999L ? 1 : recoveredValue58 == 999L ? 0 : -1);
                           if (recoveredValue59 != 0) {
                              com.spire.presentation.AudioPlayMode recoveredValue60 = com.spire.presentation.AudioPlayMode.AUTO;
                              ((com.spire.presentation.packages.sprhjca)(this)).spr_u2019_ = recoveredValue60;
                              int recoveredValue61 = ((com.spire.presentation.packages.sprwvn)(recoveredValue17)).size();
                              if (recoveredValue61 != 1) {
                                 if (recoveredValue11 != null) {
                                    com.spire.presentation.packages.spragp recoveredValue62 = (com.spire.presentation.packages.spragp)((java.lang.Object)(arg0));
                                    super.spr_u2551__u253F_((com.spire.presentation.packages.spragp)(recoveredValue62));
                                    return;
                                 } else {
                                    com.spire.presentation.AudioVolumeType recoveredValue63 = com.spire.presentation.AudioVolumeType.MIXED;
                                    ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue63;
                                    com.spire.presentation.packages.spragp recoveredValue64 = (com.spire.presentation.packages.spragp)((java.lang.Object)(arg0));
                                    super.spr_u2551__u253F_((com.spire.presentation.packages.spragp)(recoveredValue64));
                                    return;
                                 }
                              } else {
                                 com.spire.presentation.AudioPlayMode recoveredValue65 = com.spire.presentation.AudioPlayMode.ON_CLICK;
                                 ((com.spire.presentation.packages.sprhjca)(this)).spr_u2019_ = recoveredValue65;
                                 if (recoveredValue11 != null) {
                                    com.spire.presentation.packages.spragp recoveredValue66 = (com.spire.presentation.packages.spragp)((java.lang.Object)(arg0));
                                    super.spr_u2551__u253F_((com.spire.presentation.packages.spragp)(recoveredValue66));
                                    return;
                                 } else {
                                    com.spire.presentation.AudioVolumeType recoveredValue67 = com.spire.presentation.AudioVolumeType.MIXED;
                                    ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue67;
                                    com.spire.presentation.packages.spragp recoveredValue68 = (com.spire.presentation.packages.spragp)((java.lang.Object)(arg0));
                                    super.spr_u2551__u253F_((com.spire.presentation.packages.spragp)(recoveredValue68));
                                    return;
                                 }
                              }
                           } else {
                              com.spire.presentation.AudioPlayMode recoveredValue69 = com.spire.presentation.AudioPlayMode.PRESENTATION;
                              ((com.spire.presentation.packages.sprhjca)(this)).spr_u2019_ = recoveredValue69;
                              int recoveredValue70 = ((com.spire.presentation.packages.sprwvn)(recoveredValue17)).size();
                              if (recoveredValue70 != 1) {
                                 if (recoveredValue11 != null) {
                                    com.spire.presentation.packages.spragp recoveredValue71 = (com.spire.presentation.packages.spragp)((java.lang.Object)(arg0));
                                    super.spr_u2551__u253F_((com.spire.presentation.packages.spragp)(recoveredValue71));
                                    return;
                                 } else {
                                    com.spire.presentation.AudioVolumeType recoveredValue72 = com.spire.presentation.AudioVolumeType.MIXED;
                                    ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue72;
                                    com.spire.presentation.packages.spragp recoveredValue73 = (com.spire.presentation.packages.spragp)((java.lang.Object)(arg0));
                                    super.spr_u2551__u253F_((com.spire.presentation.packages.spragp)(recoveredValue73));
                                    return;
                                 }
                              } else {
                                 com.spire.presentation.AudioPlayMode recoveredValue74 = com.spire.presentation.AudioPlayMode.ON_CLICK;
                                 ((com.spire.presentation.packages.sprhjca)(this)).spr_u2019_ = recoveredValue74;
                                 if (recoveredValue11 != null) {
                                    com.spire.presentation.packages.spragp recoveredValue75 = (com.spire.presentation.packages.spragp)((java.lang.Object)(arg0));
                                    super.spr_u2551__u253F_((com.spire.presentation.packages.spragp)(recoveredValue75));
                                    return;
                                 } else {
                                    com.spire.presentation.AudioVolumeType recoveredValue76 = com.spire.presentation.AudioVolumeType.MIXED;
                                    ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue76;
                                    com.spire.presentation.packages.spragp recoveredValue77 = (com.spire.presentation.packages.spragp)((java.lang.Object)(arg0));
                                    super.spr_u2551__u253F_((com.spire.presentation.packages.spragp)(recoveredValue77));
                                    return;
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  java.lang.Object recoveredValue78 = ((java.util.Iterator)(recoveredValue22)).next();
                  com.spire.presentation.collections.AnimationEffectCollection recoveredValue79 = (com.spire.presentation.collections.AnimationEffectCollection)((java.lang.Object)(recoveredValue78));
                  com.spire.presentation.collections.AnimationEffectCollection recoveredValue80 = recoveredValue79;
                  com.spire.presentation.packages.sprwvn recoveredValue81 = ((com.spire.presentation.collections.AnimationEffectCollection)(recoveredValue79)).spr_u2529__u3020_((com.spire.presentation.IShape)(this));
                  com.spire.presentation.packages.sprwvn recoveredValue82 = recoveredValue81;
                  java.util.Iterator recoveredValue83 = ((java.lang.Iterable)(recoveredValue81)).iterator();
                  java.util.Iterator recoveredValue84 = recoveredValue83;
                  java.util.Iterator recoveredValue85 = (java.util.Iterator)(recoveredValue83);
                  looprecoveredValue86: while (true) {
                     boolean recoveredValue87 = ((java.util.Iterator)(recoveredValue85)).hasNext();
                     if ((recoveredValue87 ? 1 : 0) == 0) {
                        continue looprecoveredValue23;
                     } else {
                        java.lang.Object recoveredValue88 = ((java.util.Iterator)(recoveredValue84)).next();
                        com.spire.presentation.drawing.animation.AnimationEffect recoveredValue89 = (com.spire.presentation.drawing.animation.AnimationEffect)((java.lang.Object)(recoveredValue88));
                        com.spire.presentation.drawing.animation.AnimationEffect recoveredValue90 = recoveredValue89;
                        int recoveredValue91 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue17), (java.lang.Object)(recoveredValue90));
                        java.util.Iterator recoveredValue92 = (java.util.Iterator)(recoveredValue84);
                        recoveredValue85 = recoveredValue92;
                        continue looprecoveredValue86;
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.drawing.timeline.TimeNode recoveredValue93 = recoveredValue7[recoveredValue12];
            com.spire.presentation.drawing.timeline.TimeNode recoveredValue94 = recoveredValue93;
            boolean recoveredValue95 = ((java.lang.Object)(recoveredValue93) instanceof com.spire.presentation.drawing.timeline.TimeNodeAudioEx);
            if ((recoveredValue95 ? 1 : 0) == 0) {
               int recoveredValue96 = recoveredValue12 + (1);
               com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue97 = (com.spire.presentation.drawing.timeline.TimeNodeAudioEx)(recoveredValue11);
               int recoveredValue98 = (int)(recoveredValue96);
               int recoveredValue99 = (int)(recoveredValue96);
               recoveredValue11 = recoveredValue97;
               recoveredValue12 = recoveredValue98;
               recoveredValue13 = recoveredValue99;
               continue looprecoveredValue14;
            } else {
               com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue100 = (com.spire.presentation.drawing.timeline.TimeNodeAudioEx)((java.lang.Object)(recoveredValue94));
               com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue101 = recoveredValue100;
               boolean recoveredValue102 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue101)).spr_u201D_;
               if ((recoveredValue102 ? 1 : 0) != 0) {
                  ((com.spire.presentation.packages.sprhjca)(this)).spr_u2593__u2026_((boolean)(((0 & 1) != 0)));
                  float recoveredValue103 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue101)).spr_u2046_;
                  int recoveredValue104 = (recoveredValue103 > java.lang.Float.intBitsToFloat(2139095040) ? 1 : recoveredValue103 == java.lang.Float.intBitsToFloat(2139095040) ? 0 : -1);
                  if (recoveredValue104 != 0) {
                     ((com.spire.presentation.packages.sprhjca)(this)).isLoop((boolean)(((0 & 1) != 0)));
                     boolean recoveredValue105 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue101)).spr_u2026_;
                     if ((recoveredValue105 ? 1 : 0) == 0) {
                        float recoveredValue106 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue101)).spr_u2018_;
                        double recoveredValue107 = (double)(recoveredValue106);
                        int recoveredValue108 = (recoveredValue107 > 0.8D ? 1 : recoveredValue107 == 0.8D ? 0 : -1);
                        if (recoveredValue108 < 0) {
                           float recoveredValue109 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue101)).spr_u2018_;
                           double recoveredValue110 = (double)(recoveredValue109);
                           int recoveredValue111 = (recoveredValue110 > 0.5D ? 1 : recoveredValue110 == 0.5D ? 0 : -1);
                           if (recoveredValue111 < 0) {
                              float recoveredValue112 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue101)).spr_u2018_;
                              double recoveredValue113 = (double)(recoveredValue112);
                              int recoveredValue114 = (recoveredValue113 > 0.2D ? 1 : recoveredValue113 == 0.2D ? 0 : -1);
                              if (recoveredValue114 < 0) {
                                 int recoveredValue115 = recoveredValue12 + (1);
                                 com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue116 = (com.spire.presentation.drawing.timeline.TimeNodeAudioEx)(recoveredValue101);
                                 int recoveredValue117 = (int)(recoveredValue115);
                                 int recoveredValue118 = (int)(recoveredValue115);
                                 recoveredValue11 = recoveredValue116;
                                 recoveredValue12 = recoveredValue117;
                                 recoveredValue13 = recoveredValue118;
                                 continue looprecoveredValue14;
                              } else {
                                 com.spire.presentation.AudioVolumeType recoveredValue119 = com.spire.presentation.AudioVolumeType.LOW;
                                 ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue119;
                                 int recoveredValue120 = recoveredValue12 + (1);
                                 com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue121 = (com.spire.presentation.drawing.timeline.TimeNodeAudioEx)(recoveredValue101);
                                 int recoveredValue122 = (int)(recoveredValue120);
                                 int recoveredValue123 = (int)(recoveredValue120);
                                 recoveredValue11 = recoveredValue121;
                                 recoveredValue12 = recoveredValue122;
                                 recoveredValue13 = recoveredValue123;
                                 continue looprecoveredValue14;
                              }
                           } else {
                              com.spire.presentation.AudioVolumeType recoveredValue124 = com.spire.presentation.AudioVolumeType.MEDIUM;
                              ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue124;
                              int recoveredValue125 = recoveredValue12 + (1);
                              com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue126 = (com.spire.presentation.drawing.timeline.TimeNodeAudioEx)(recoveredValue101);
                              int recoveredValue127 = (int)(recoveredValue125);
                              int recoveredValue128 = (int)(recoveredValue125);
                              recoveredValue11 = recoveredValue126;
                              recoveredValue12 = recoveredValue127;
                              recoveredValue13 = recoveredValue128;
                              continue looprecoveredValue14;
                           }
                        } else {
                           com.spire.presentation.AudioVolumeType recoveredValue129 = com.spire.presentation.AudioVolumeType.LOUD;
                           ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue129;
                           int recoveredValue130 = recoveredValue12 + (1);
                           com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue131 = (com.spire.presentation.drawing.timeline.TimeNodeAudioEx)(recoveredValue101);
                           int recoveredValue132 = (int)(recoveredValue130);
                           int recoveredValue133 = (int)(recoveredValue130);
                           recoveredValue11 = recoveredValue131;
                           recoveredValue12 = recoveredValue132;
                           recoveredValue13 = recoveredValue133;
                           continue looprecoveredValue14;
                        }
                     } else {
                        com.spire.presentation.AudioVolumeType recoveredValue134 = com.spire.presentation.AudioVolumeType.MUTE;
                        ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue134;
                        int recoveredValue135 = recoveredValue12 + (1);
                        com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue136 = (com.spire.presentation.drawing.timeline.TimeNodeAudioEx)(recoveredValue101);
                        int recoveredValue137 = (int)(recoveredValue135);
                        int recoveredValue138 = (int)(recoveredValue135);
                        recoveredValue11 = recoveredValue136;
                        recoveredValue12 = recoveredValue137;
                        recoveredValue13 = recoveredValue138;
                        continue looprecoveredValue14;
                     }
                  } else {
                     ((com.spire.presentation.packages.sprhjca)(this)).isLoop((boolean)(((1 & 1) != 0)));
                     boolean recoveredValue139 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue101)).spr_u2026_;
                     if ((recoveredValue139 ? 1 : 0) == 0) {
                        float recoveredValue140 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue101)).spr_u2018_;
                        double recoveredValue141 = (double)(recoveredValue140);
                        int recoveredValue142 = (recoveredValue141 > 0.8D ? 1 : recoveredValue141 == 0.8D ? 0 : -1);
                        if (recoveredValue142 < 0) {
                           float recoveredValue143 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue101)).spr_u2018_;
                           double recoveredValue144 = (double)(recoveredValue143);
                           int recoveredValue145 = (recoveredValue144 > 0.5D ? 1 : recoveredValue144 == 0.5D ? 0 : -1);
                           if (recoveredValue145 < 0) {
                              float recoveredValue146 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue101)).spr_u2018_;
                              double recoveredValue147 = (double)(recoveredValue146);
                              int recoveredValue148 = (recoveredValue147 > 0.2D ? 1 : recoveredValue147 == 0.2D ? 0 : -1);
                              if (recoveredValue148 < 0) {
                                 int recoveredValue149 = recoveredValue12 + (1);
                                 com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue150 = (com.spire.presentation.drawing.timeline.TimeNodeAudioEx)(recoveredValue101);
                                 int recoveredValue151 = (int)(recoveredValue149);
                                 int recoveredValue152 = (int)(recoveredValue149);
                                 recoveredValue11 = recoveredValue150;
                                 recoveredValue12 = recoveredValue151;
                                 recoveredValue13 = recoveredValue152;
                                 continue looprecoveredValue14;
                              } else {
                                 com.spire.presentation.AudioVolumeType recoveredValue153 = com.spire.presentation.AudioVolumeType.LOW;
                                 ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue153;
                                 int recoveredValue154 = recoveredValue12 + (1);
                                 com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue155 = (com.spire.presentation.drawing.timeline.TimeNodeAudioEx)(recoveredValue101);
                                 int recoveredValue156 = (int)(recoveredValue154);
                                 int recoveredValue157 = (int)(recoveredValue154);
                                 recoveredValue11 = recoveredValue155;
                                 recoveredValue12 = recoveredValue156;
                                 recoveredValue13 = recoveredValue157;
                                 continue looprecoveredValue14;
                              }
                           } else {
                              com.spire.presentation.AudioVolumeType recoveredValue158 = com.spire.presentation.AudioVolumeType.MEDIUM;
                              ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue158;
                              int recoveredValue159 = recoveredValue12 + (1);
                              com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue160 = (com.spire.presentation.drawing.timeline.TimeNodeAudioEx)(recoveredValue101);
                              int recoveredValue161 = (int)(recoveredValue159);
                              int recoveredValue162 = (int)(recoveredValue159);
                              recoveredValue11 = recoveredValue160;
                              recoveredValue12 = recoveredValue161;
                              recoveredValue13 = recoveredValue162;
                              continue looprecoveredValue14;
                           }
                        } else {
                           com.spire.presentation.AudioVolumeType recoveredValue163 = com.spire.presentation.AudioVolumeType.LOUD;
                           ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue163;
                           int recoveredValue164 = recoveredValue12 + (1);
                           com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue165 = (com.spire.presentation.drawing.timeline.TimeNodeAudioEx)(recoveredValue101);
                           int recoveredValue166 = (int)(recoveredValue164);
                           int recoveredValue167 = (int)(recoveredValue164);
                           recoveredValue11 = recoveredValue165;
                           recoveredValue12 = recoveredValue166;
                           recoveredValue13 = recoveredValue167;
                           continue looprecoveredValue14;
                        }
                     } else {
                        com.spire.presentation.AudioVolumeType recoveredValue168 = com.spire.presentation.AudioVolumeType.MUTE;
                        ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue168;
                        int recoveredValue169 = recoveredValue12 + (1);
                        com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue170 = (com.spire.presentation.drawing.timeline.TimeNodeAudioEx)(recoveredValue101);
                        int recoveredValue171 = (int)(recoveredValue169);
                        int recoveredValue172 = (int)(recoveredValue169);
                        recoveredValue11 = recoveredValue170;
                        recoveredValue12 = recoveredValue171;
                        recoveredValue13 = recoveredValue172;
                        continue looprecoveredValue14;
                     }
                  }
               } else {
                  ((com.spire.presentation.packages.sprhjca)(this)).spr_u2593__u2026_((boolean)(((1 & 1) != 0)));
                  float recoveredValue173 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue101)).spr_u2046_;
                  int recoveredValue174 = (recoveredValue173 > java.lang.Float.intBitsToFloat(2139095040) ? 1 : recoveredValue173 == java.lang.Float.intBitsToFloat(2139095040) ? 0 : -1);
                  if (recoveredValue174 != 0) {
                     ((com.spire.presentation.packages.sprhjca)(this)).isLoop((boolean)(((0 & 1) != 0)));
                     boolean recoveredValue175 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue101)).spr_u2026_;
                     if ((recoveredValue175 ? 1 : 0) == 0) {
                        float recoveredValue176 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue101)).spr_u2018_;
                        double recoveredValue177 = (double)(recoveredValue176);
                        int recoveredValue178 = (recoveredValue177 > 0.8D ? 1 : recoveredValue177 == 0.8D ? 0 : -1);
                        if (recoveredValue178 < 0) {
                           float recoveredValue179 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue101)).spr_u2018_;
                           double recoveredValue180 = (double)(recoveredValue179);
                           int recoveredValue181 = (recoveredValue180 > 0.5D ? 1 : recoveredValue180 == 0.5D ? 0 : -1);
                           if (recoveredValue181 < 0) {
                              float recoveredValue182 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue101)).spr_u2018_;
                              double recoveredValue183 = (double)(recoveredValue182);
                              int recoveredValue184 = (recoveredValue183 > 0.2D ? 1 : recoveredValue183 == 0.2D ? 0 : -1);
                              if (recoveredValue184 < 0) {
                                 int recoveredValue185 = recoveredValue12 + (1);
                                 com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue186 = (com.spire.presentation.drawing.timeline.TimeNodeAudioEx)(recoveredValue101);
                                 int recoveredValue187 = (int)(recoveredValue185);
                                 int recoveredValue188 = (int)(recoveredValue185);
                                 recoveredValue11 = recoveredValue186;
                                 recoveredValue12 = recoveredValue187;
                                 recoveredValue13 = recoveredValue188;
                                 continue looprecoveredValue14;
                              } else {
                                 com.spire.presentation.AudioVolumeType recoveredValue189 = com.spire.presentation.AudioVolumeType.LOW;
                                 ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue189;
                                 int recoveredValue190 = recoveredValue12 + (1);
                                 com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue191 = (com.spire.presentation.drawing.timeline.TimeNodeAudioEx)(recoveredValue101);
                                 int recoveredValue192 = (int)(recoveredValue190);
                                 int recoveredValue193 = (int)(recoveredValue190);
                                 recoveredValue11 = recoveredValue191;
                                 recoveredValue12 = recoveredValue192;
                                 recoveredValue13 = recoveredValue193;
                                 continue looprecoveredValue14;
                              }
                           } else {
                              com.spire.presentation.AudioVolumeType recoveredValue194 = com.spire.presentation.AudioVolumeType.MEDIUM;
                              ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue194;
                              int recoveredValue195 = recoveredValue12 + (1);
                              com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue196 = (com.spire.presentation.drawing.timeline.TimeNodeAudioEx)(recoveredValue101);
                              int recoveredValue197 = (int)(recoveredValue195);
                              int recoveredValue198 = (int)(recoveredValue195);
                              recoveredValue11 = recoveredValue196;
                              recoveredValue12 = recoveredValue197;
                              recoveredValue13 = recoveredValue198;
                              continue looprecoveredValue14;
                           }
                        } else {
                           com.spire.presentation.AudioVolumeType recoveredValue199 = com.spire.presentation.AudioVolumeType.LOUD;
                           ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue199;
                           int recoveredValue200 = recoveredValue12 + (1);
                           com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue201 = (com.spire.presentation.drawing.timeline.TimeNodeAudioEx)(recoveredValue101);
                           int recoveredValue202 = (int)(recoveredValue200);
                           int recoveredValue203 = (int)(recoveredValue200);
                           recoveredValue11 = recoveredValue201;
                           recoveredValue12 = recoveredValue202;
                           recoveredValue13 = recoveredValue203;
                           continue looprecoveredValue14;
                        }
                     } else {
                        com.spire.presentation.AudioVolumeType recoveredValue204 = com.spire.presentation.AudioVolumeType.MUTE;
                        ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue204;
                        int recoveredValue205 = recoveredValue12 + (1);
                        com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue206 = (com.spire.presentation.drawing.timeline.TimeNodeAudioEx)(recoveredValue101);
                        int recoveredValue207 = (int)(recoveredValue205);
                        int recoveredValue208 = (int)(recoveredValue205);
                        recoveredValue11 = recoveredValue206;
                        recoveredValue12 = recoveredValue207;
                        recoveredValue13 = recoveredValue208;
                        continue looprecoveredValue14;
                     }
                  } else {
                     ((com.spire.presentation.packages.sprhjca)(this)).isLoop((boolean)(((1 & 1) != 0)));
                     boolean recoveredValue209 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue101)).spr_u2026_;
                     if ((recoveredValue209 ? 1 : 0) == 0) {
                        float recoveredValue210 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue101)).spr_u2018_;
                        double recoveredValue211 = (double)(recoveredValue210);
                        int recoveredValue212 = (recoveredValue211 > 0.8D ? 1 : recoveredValue211 == 0.8D ? 0 : -1);
                        if (recoveredValue212 < 0) {
                           float recoveredValue213 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue101)).spr_u2018_;
                           double recoveredValue214 = (double)(recoveredValue213);
                           int recoveredValue215 = (recoveredValue214 > 0.5D ? 1 : recoveredValue214 == 0.5D ? 0 : -1);
                           if (recoveredValue215 < 0) {
                              float recoveredValue216 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue101)).spr_u2018_;
                              double recoveredValue217 = (double)(recoveredValue216);
                              int recoveredValue218 = (recoveredValue217 > 0.2D ? 1 : recoveredValue217 == 0.2D ? 0 : -1);
                              if (recoveredValue218 < 0) {
                                 int recoveredValue219 = recoveredValue12 + (1);
                                 com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue220 = (com.spire.presentation.drawing.timeline.TimeNodeAudioEx)(recoveredValue101);
                                 int recoveredValue221 = (int)(recoveredValue219);
                                 int recoveredValue222 = (int)(recoveredValue219);
                                 recoveredValue11 = recoveredValue220;
                                 recoveredValue12 = recoveredValue221;
                                 recoveredValue13 = recoveredValue222;
                                 continue looprecoveredValue14;
                              } else {
                                 com.spire.presentation.AudioVolumeType recoveredValue223 = com.spire.presentation.AudioVolumeType.LOW;
                                 ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue223;
                                 int recoveredValue224 = recoveredValue12 + (1);
                                 com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue225 = (com.spire.presentation.drawing.timeline.TimeNodeAudioEx)(recoveredValue101);
                                 int recoveredValue226 = (int)(recoveredValue224);
                                 int recoveredValue227 = (int)(recoveredValue224);
                                 recoveredValue11 = recoveredValue225;
                                 recoveredValue12 = recoveredValue226;
                                 recoveredValue13 = recoveredValue227;
                                 continue looprecoveredValue14;
                              }
                           } else {
                              com.spire.presentation.AudioVolumeType recoveredValue228 = com.spire.presentation.AudioVolumeType.MEDIUM;
                              ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue228;
                              int recoveredValue229 = recoveredValue12 + (1);
                              com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue230 = (com.spire.presentation.drawing.timeline.TimeNodeAudioEx)(recoveredValue101);
                              int recoveredValue231 = (int)(recoveredValue229);
                              int recoveredValue232 = (int)(recoveredValue229);
                              recoveredValue11 = recoveredValue230;
                              recoveredValue12 = recoveredValue231;
                              recoveredValue13 = recoveredValue232;
                              continue looprecoveredValue14;
                           }
                        } else {
                           com.spire.presentation.AudioVolumeType recoveredValue233 = com.spire.presentation.AudioVolumeType.LOUD;
                           ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue233;
                           int recoveredValue234 = recoveredValue12 + (1);
                           com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue235 = (com.spire.presentation.drawing.timeline.TimeNodeAudioEx)(recoveredValue101);
                           int recoveredValue236 = (int)(recoveredValue234);
                           int recoveredValue237 = (int)(recoveredValue234);
                           recoveredValue11 = recoveredValue235;
                           recoveredValue12 = recoveredValue236;
                           recoveredValue13 = recoveredValue237;
                           continue looprecoveredValue14;
                        }
                     } else {
                        com.spire.presentation.AudioVolumeType recoveredValue238 = com.spire.presentation.AudioVolumeType.MUTE;
                        ((com.spire.presentation.packages.sprhjca)(this)).spr_u2018_ = recoveredValue238;
                        int recoveredValue239 = recoveredValue12 + (1);
                        com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue240 = (com.spire.presentation.drawing.timeline.TimeNodeAudioEx)(recoveredValue101);
                        int recoveredValue241 = (int)(recoveredValue239);
                        int recoveredValue242 = (int)(recoveredValue239);
                        recoveredValue11 = recoveredValue240;
                        recoveredValue12 = recoveredValue241;
                        recoveredValue13 = recoveredValue242;
                        continue looprecoveredValue14;
                     }
                  }
               }
            }
         }
      }
   }

   public void spr_u25D0__u3028_/* $VF was: spr◐〨 */() throws DocumentEditException {
      this.getPictureFill()
         .getPicture()
         .setEmbedImage(this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u251C__u2155_/* $VF was: spr├⅕ */().spr_u2524__u3020_/* $VF was: spr┤〠 */());
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void setPlayMode(AudioPlayMode audioplaymode) throws InvocationTargetException, AppException, InstantiationException, IllegalAccessException {
      this.spr_u2019_ = audioplaymode;
      switch (sprxkca.spr_u2031_[this.spr_u2019_.ordinal()]) {
         case 1:
            return;
         case 2:
            Iterator iterator2;
            Iterator iterator4 = iterator2 = this.getSlide().getTimeline().getInteractiveSequences().iterator();

            while (iterator4.hasNext()) {
               AnimationEffectCollection animationeffectcollection2 = (AnimationEffectCollection)iterator2.next();
               iterator4 = iterator2;
               animationeffectcollection2.spr_u3004__u3020_/* $VF was: spr〄〠 */(this);
            }

            this.getSlide().getTimeline().getMainSequence().spr_u3004__u3020_/* $VF was: spr〄〠 */(this);

            try {
               this.getSlide()
                  .getTimeline()
                  .getMainSequence()
                  .spr_u2593__u3020_/* $VF was: spr▓〠 */(this, AnimationEffectType.MEDIA_PLAY, AnimationEffectSubtype.NONE, AnimationTriggerType.AFTER_PREVIOUS);
               return;
            } catch (Exception exception1) {
               exception1.printStackTrace();
               return;
            }
         case 3:
            Iterator a;
            Iterator iterator3 = a = this.getSlide().getTimeline().getInteractiveSequences().iterator();

            while (iterator3.hasNext()) {
               AnimationEffectCollection animationeffectcollection1 = (AnimationEffectCollection)a.next();
               iterator3 = a;
               animationeffectcollection1.spr_u3004__u3020_/* $VF was: spr〄〠 */(this);
            }

            this.getSlide().getTimeline().getMainSequence().spr_u3004__u3020_/* $VF was: spr〄〠 */(this);
            AnimationEffectCollection animationeffectcollection = this.getSlide().getTimeline().getInteractiveSequences().add(this);

            try {
               animationeffectcollection.spr_u2593__u3020_/* $VF was: spr▓〠 */(
                  this, AnimationEffectType.MEDIA_PLAY, AnimationEffectSubtype.NONE, AnimationTriggerType.ON_PAGE_CLICK
               );
               return;
            } catch (Exception exception) {
               exception.printStackTrace();
               return;
            }
         case 4:
            Iterator a__local178_22;
            for (Iterator iterator5 = a__local178_22 = this.getSlide().getTimeline().getInteractiveSequences().iterator(); iterator5.hasNext(); iterator5 = a__local178_22) {
               ((AnimationEffectCollection)a__local178_22.next()).spr_u3004__u3020_/* $VF was: spr〄〠 */(this);
            }

            this.getSlide().getTimeline().getMainSequence().spr_u3004__u3020_/* $VF was: spr〄〠 */(this);

            try {
               this.getSlide()
                  .getTimeline()
                  .getMainSequence()
                  .spr_u2593__u3020_/* $VF was: spr▓〠 */(this, AnimationEffectType.MEDIA_PLAY, AnimationEffectSubtype.NONE, AnimationTriggerType.AFTER_PREVIOUS);
               return;
            } catch (Exception exception2) {
               exception2.printStackTrace();
            }
      }
   }

   public boolean spr_u215C__u2153_/* $VF was: spr⅜⅓ */(spreen spreen) throws Exception {
      this.spr_u2046_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
         this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u322B__u20E1__u2154_/* $VF was: spr㈫⃡⅔ */().append(spreen), sprfrca.class
      );
      return true;
   }

   @Override
   public void setFadeOutDuration(float f) {
      this.spr_u2022_ = f;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprhjca(ActiveSlide activeslide, sprowy sprowy) throws Exception {
      super(activeslide, sprowy);
      sprhjca sprhjca;
      this.spr_u203C_ = "";
      this.spr_u203B_ = sprjsca.NONE;
      this.spr_u2018_ = AudioVolumeType.MIXED;
      this.spr_u2020_ = new AudioCD();
      sprnxy sprnxy = (sprnxy)sprowy.spr_u2326__u253B_/* $VF was: spr⌦┻ */();
      sprbgz sprbgz = sprowy.spr_u2155__u2591_/* $VF was: spr⅕░ */().spr_u25A5__u2590_/* $VF was: spr▥▐ */();
      sprhfr sprhfr = null;
      sprhfr = sprbgz.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u201D_, "http://schemas.openxmlformats.org/drawingml/2006/main");
      this.spr_u203B_ = sprjsca.spr_u322D__u20DF__u2157_/* $VF was: spr㈭⃟⅗ */(spr_u00AE_.spr_u251A_/* $VF was: spr┚ */(sprhfr.spr_u25A7__u253B_/* $VF was: spr▧┻ */()));
      String s = null;
      String s1 = null;
      String s2;
      switch (sprxkca.spr_u201D_[this.spr_u203B_.ordinal()]) {
         case 1: {

            s = sprhfr.spr_u258B__u253B_/* $VF was: spr▋┻ */("link", sprnxy.spr_u2020_);
            sprhfr sprhfrxx;
            if ((sprhfrxx = this.spr_u2243_.spr_u253C__u253A_/* $VF was: spr┼┺ */("{DAA4B4D4-6D71-4841-9C94-3DE7FCFB9230}")) != null
               && (sprhfrxx = sprhfrxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("media", "http://schemas.microsoft.com/office/powerpoint/2010/main")) != null) {
               if (sprhfrxx.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */("embed", "http://schemas.openxmlformats.org/officeDocument/2006/relationships")) {
                  s1 = sprhfrxx.spr_u258B__u253B_/* $VF was: spr▋┻ */("embed", "http://schemas.openxmlformats.org/officeDocument/2006/relationships");
               }

               if (sprhfrxx.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */("link", "http://schemas.openxmlformats.org/officeDocument/2006/relationships")) {
                  s2 = s = sprhfrxx.spr_u258B__u253B_/* $VF was: spr▋┻ */("link", "http://schemas.openxmlformats.org/officeDocument/2006/relationships");
                  break;
               }
            }

            s2 = s;
            break;
         }
         case 2:
            s1 = sprhfr.spr_u258B__u253B_/* $VF was: spr▋┻ */("embed", sprnxy.spr_u2020_);
            s2 = s;
            break;
         case 3: {
            sprhfr sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("st", "http://schemas.openxmlformats.org/drawingml/2006/main");
            this.getAudioCd().setStartTrack(sprhfrx.spr_u251F__u253B_/* $VF was: spr┟┻ */("track", "", 0));
            this.getAudioCd().setStartTime(sprhfrx.spr_u251F__u253B_/* $VF was: spr┟┻ */("time", "", 0));
            sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("end", "http://schemas.openxmlformats.org/drawingml/2006/main");
            s2 = s;
            this.getAudioCd().setEndTrack(sprhfrx.spr_u251F__u253B_/* $VF was: spr┟┻ */("track", "", 0));
            this.getAudioCd().setEndTime(sprhfrx.spr_u251F__u253B_/* $VF was: spr┟┻ */("time", "", 0));
            break;
         }
         default:
            throw new AppException(sprywa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q:~7r?7/x{e>v?7:b?~49"));
      }

      if (s2 != null && s.length() > 0 && sprnxy.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u251A_/* $VF was: spr┚ */(s).spr_u2586__u258F_/* $VF was: spr▆▏ */() == TriState.TRUE) {
         label38: {
            try {
               sprspga sprspga = new sprspga(sprnxy.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u251A_/* $VF was: spr┚ */(s).spr_u2504__u21C7_/* $VF was: spr┄⇇ */());
               this.spr_u2031_ = sprspga.spr_u2440__uFE3B__uFEFF__u2014_/* $VF was: spr⑀︻﻿— */();
            } catch (Exception exception) {
               sprhjca = this;
               spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception);
               this.spr_u2031_ = sprnxy.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u251A_/* $VF was: spr┚ */(s).spr_u2504__u21C7_/* $VF was: spr┄⇇ */();
               break label38;
            }

            sprhjca = this;
         }

         sprhjca.spr_u203C_ = sprazia.spr_u2579__u2326__uFEFF__u2014_/* $VF was: spr╹⌦﻿— */(this.spr_u2031_);
      }

      if (s1 != null && s1.length() > 0) {
         this.spr_u2046_ = this.getPresentation()
            .spr_u2547__u2154_/* $VF was: spr╇⅔ */()
            .spr_u322B__u20E1__u2154_/* $VF was: spr㈫⃡⅔ */()
            .spr_u21A0__u3004_/* $VF was: spr↠〄 */(sprnxy.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u251A_/* $VF was: spr┚ */(s1).spr_u2504__u21C7_/* $VF was: spr┄⇇ */());
      }
   }

   public static boolean spr_u252D__u2157_/* $VF was: spr┭⅗ */(TimeNode timenode, sprvfia sprvfia, TimeNode[] atimenode) {
      Iterator iterator = timenode.getChildNodes().iterator();

      while (iterator.hasNext()) {
         TimeNode a;
         if (sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */((a = (TimeNode)iterator.next()).spr_u2327_) == sprvfia) {
            atimenode[0] = a;
            return false;
         }

         if (!spr_u252D__u2157_/* $VF was: spr┭⅗ */(a, sprvfia, atimenode)) {
            return false;
         }
      }

      return true;
   }

   @Override
   public float getTrimFromStart() {
      return this.spr_u00A9_;
   }

   @Override
   public void isPlayInBackground(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   @Override
   public boolean isPlayInBackground() {
      return this.spr_u2026_;
   }

   @Override
   public void setTrimFromStart(float f) {
      this.spr_u00A9_ = f;
   }

   @Override
   public boolean isEmbedded() {
      return this.spr_u2046_ != null;
   }

   @Override
   public float getFadeOutDuration() {
      return this.spr_u2022_;
   }

   @Override
   public void setVolume(AudioVolumeType audiovolumetype) {
      this.spr_u2018_ = audiovolumetype;
   }

   @Override
   public void setData(IAudioData iaudiodata) throws DocumentEditException {
      if (iaudiodata != null && this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */() != spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(iaudiodata, sprfrca.class).spr_u201D_) {
         throw new DocumentEditException(spryzha.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u0005y\nz\u001ez\u0002|\t?\u001cm\tl\tq\u0018~\u0018v\u0003qB"));
      }

      this.spr_u2046_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(iaudiodata, sprfrca.class);
   }

   static {
      float[] afloat = new float[4];
      boolean flag = true;
      afloat[0] = 0.0F;
      afloat[1] = 0.2F;
      afloat[2] = 0.5F;
      afloat[3] = 0.8F;
      spr_u2122_ = afloat;
      String[] astring = new String[3];
      flag = true;
      astring[0] = "audioFile";
      astring[1] = "wavAudioFile";
      astring[2] = "audioCd";
      spr_u201D_ = astring;
      spr_u00AE_ = new sprvqz(spr_u201D_);
   }

   @Override
   public AudioCD getAudioCd() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u2508__u253F_/* $VF was: spr┈┿ */(sprgoca sprgoca, spragp spragp) throws Exception {
      super.spr_u2508__u253F_/* $VF was: spr┈┿ */(sprgoca, spragp);
      AudioPlayMode a = this.spr_u2019_;
      this.spr_u2019_ = AudioPlayMode.MIXED;
      this.setPlayMode(a);
   }

   public void spr_u2021__u2158_/* $VF was: spr‡⅘ */(sprgoca sprgoca, sprmy sprmy) throws Exception {
      super.spr_u2508__u253F_/* $VF was: spr┈┿ */(sprgoca, (spragp)sprmy);
      AudioPlayMode a = this.spr_u2019_;
      this.spr_u2019_ = AudioPlayMode.MIXED;
      this.setPlayMode(a);
   }

   @Override
   public boolean spr_u2581__u2026_/* $VF was: spr▁… */() {
      return this.spr_u2021_;
   }

   @Override
   public void spr_u232C__u2540_(com.spire.presentation.packages.sprdpz arg0) throws java.lang.Exception {
      com.spire.presentation.packages.sprhfr recoveredValue0 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
      joinrecoveredValue1: {
if (recoveredValue0 != null) {
         
         break joinrecoveredValue1;
      } else {
         com.spire.presentation.packages.sprnxy recoveredValue18;
         tryExitrecoveredValue3: {
   try {
            com.spire.presentation.ActiveSlide recoveredValue4 = ((com.spire.presentation.packages.sprhjca)(this)).getParent();
            com.spire.presentation.packages.sprnxy recoveredValue5 = ((com.spire.presentation.ActiveSlide)(recoveredValue4)).spr_u203B__u2591_();
            com.spire.presentation.packages.sprnxy recoveredValue6 = recoveredValue5;
            recoveredValue18 = (com.spire.presentation.packages.sprnxy)(recoveredValue6);
            break tryExitrecoveredValue3;
         } catch (java.lang.Exception recoveredValue8) {
            ((java.lang.Exception)(recoveredValue8)).printStackTrace();
            com.spire.presentation.ShapeCollection recoveredValue9 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
            com.spire.presentation.GroupShape recoveredValue10 = ((com.spire.presentation.collections.ShapeList)(recoveredValue9)).spr_u2023_;
            com.spire.presentation.packages.sprhfr recoveredValue11 = ((com.spire.presentation.Shape)(recoveredValue10)).spr_uFE3B_;
            java.lang.String recoveredValue12 = "pic";
            java.lang.String recoveredValue13 = "http://schemas.openxmlformats.org/presentationml/2006/main";
            com.spire.presentation.packages.sprhfr recoveredValue14 = ((com.spire.presentation.packages.sprhfr)(recoveredValue11)).spr_u25A1__u253B_((java.lang.String)(recoveredValue12), (java.lang.String)(recoveredValue13));
            ((com.spire.presentation.Shape)(this)).spr_uFE3B_ = recoveredValue14;
            java.lang.String recoveredValue15 = "nvPicPr";
            java.lang.String recoveredValue16 = "spPr";
            ((com.spire.presentation.packages.sprhjca)(this)).spr_u2587__u253F_((java.lang.String)(recoveredValue15), (java.lang.String)(recoveredValue16));
            
            break joinrecoveredValue1;
         }
         }
         com.spire.presentation.ShapeCollection recoveredValue19 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
         com.spire.presentation.GroupShape recoveredValue20 = ((com.spire.presentation.collections.ShapeList)(recoveredValue19)).spr_u2023_;
         com.spire.presentation.packages.sprhfr recoveredValue21 = ((com.spire.presentation.Shape)(recoveredValue20)).spr_uFE3B_;
         java.lang.String recoveredValue22 = "pic";
         java.lang.String recoveredValue23 = "http://schemas.openxmlformats.org/presentationml/2006/main";
         com.spire.presentation.packages.sprhfr recoveredValue24 = ((com.spire.presentation.packages.sprhfr)(recoveredValue21)).spr_u25A1__u253B_((java.lang.String)(recoveredValue22), (java.lang.String)(recoveredValue23));
         ((com.spire.presentation.Shape)(this)).spr_uFE3B_ = recoveredValue24;
         java.lang.String recoveredValue25 = "nvPicPr";
         java.lang.String recoveredValue26 = "spPr";
         ((com.spire.presentation.packages.sprhjca)(this)).spr_u2587__u253F_((java.lang.String)(recoveredValue25), (java.lang.String)(recoveredValue26));
         
         break joinrecoveredValue1;
      }
      }
      com.spire.presentation.packages.sprjsca recoveredValue28 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u203B_;
      com.spire.presentation.packages.sprjsca recoveredValue29 = com.spire.presentation.packages.sprjsca.AUDIO_CD;
      joinrecoveredValue30: {
if (((java.lang.Object)(recoveredValue28)) == ((java.lang.Object)(recoveredValue29))) {
         
         break joinrecoveredValue30;
      } else {
         com.spire.presentation.packages.sprfrca recoveredValue32 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2046_;
         if (recoveredValue32 == null) {
            com.spire.presentation.packages.sprjsca recoveredValue33 = com.spire.presentation.packages.sprjsca.AUDIO_FILE;
            ((com.spire.presentation.packages.sprhjca)(this)).spr_u203B_ = recoveredValue33;
            
            break joinrecoveredValue30;
         } else {
            com.spire.presentation.packages.sprfrca recoveredValue35 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2046_;
            if (recoveredValue35 == null) {
               com.spire.presentation.packages.sprjsca recoveredValue36 = com.spire.presentation.packages.sprjsca.WAV_AUDIO_FILE;
               ((com.spire.presentation.packages.sprhjca)(this)).spr_u203B_ = recoveredValue36;
               
               break joinrecoveredValue30;
            } else {
               java.lang.String recoveredValue38 = "audio/wav";
               com.spire.presentation.packages.sprfrca recoveredValue39 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2046_;
               java.lang.String recoveredValue40 = ((com.spire.presentation.packages.sprfrca)(recoveredValue39)).getContentType();
               boolean recoveredValue41 = ((java.lang.String)(recoveredValue38)).equals((java.lang.Object)(recoveredValue40));
               if ((recoveredValue41 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprjsca recoveredValue42 = com.spire.presentation.packages.sprjsca.AUDIO_FILE;
                  ((com.spire.presentation.packages.sprhjca)(this)).spr_u203B_ = recoveredValue42;
                  
                  break joinrecoveredValue30;
               } else {
                  com.spire.presentation.drawing.ExtensionList recoveredValue44 = ((com.spire.presentation.Shape)(this)).spr_u2243_;
                  java.lang.String recoveredValue45 = "{DAA4B4D4-6D71-4841-9C94-3DE7FCFB9230}";
                  com.spire.presentation.packages.sprhfr recoveredValue46 = ((com.spire.presentation.drawing.ExtensionList)(recoveredValue44)).spr_u253C__u253A_((java.lang.String)(recoveredValue45));
                  if (recoveredValue46 == null) {
                     com.spire.presentation.packages.sprjsca recoveredValue47 = com.spire.presentation.packages.sprjsca.WAV_AUDIO_FILE;
                     ((com.spire.presentation.packages.sprhjca)(this)).spr_u203B_ = recoveredValue47;
                     
                     break joinrecoveredValue30;
                  } else {
                     com.spire.presentation.packages.sprjsca recoveredValue49 = com.spire.presentation.packages.sprjsca.AUDIO_FILE;
                     ((com.spire.presentation.packages.sprhjca)(this)).spr_u203B_ = recoveredValue49;
                     
                     break joinrecoveredValue30;
                  }
               }
            }
         }
      }
      }
      com.spire.presentation.packages.sprhfr recoveredValue51 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
      com.spire.presentation.packages.sprowy recoveredValue52 = (com.spire.presentation.packages.sprowy)((java.lang.Object)(recoveredValue51));
      com.spire.presentation.packages.sprkyy recoveredValue53 = ((com.spire.presentation.packages.sprowy)(recoveredValue52)).spr_u2155__u2591_();
      com.spire.presentation.packages.sprbgz recoveredValue54 = ((com.spire.presentation.packages.sprkyy)(recoveredValue53)).spr_u25A5__u2590_();
      java.lang.String[] recoveredValue55 = com.spire.presentation.packages.sprhjca.spr_u201D_;
      java.lang.String[] recoveredValue56 = com.spire.presentation.packages.sprhjca.spr_u201D_;
      com.spire.presentation.packages.sprjsca recoveredValue57 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u203B_;
      int recoveredValue58 = ((com.spire.presentation.packages.sprjsca)(recoveredValue57)).spr_u2540_();
      java.lang.String recoveredValue59 = recoveredValue56[recoveredValue58];
      java.lang.String recoveredValue60 = "http://schemas.openxmlformats.org/drawingml/2006/main";
      com.spire.presentation.packages.sprhfr recoveredValue61 = ((com.spire.presentation.packages.sprbgz)(recoveredValue54)).spr_u2536__u253B_((java.lang.String[])(recoveredValue55), (java.lang.String)(recoveredValue59), (java.lang.String)(recoveredValue60));
      com.spire.presentation.packages.sprhfr recoveredValue62 = recoveredValue61;
      com.spire.presentation.packages.sprjsca recoveredValue63 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u203B_;
      com.spire.presentation.packages.sprjsca recoveredValue64 = com.spire.presentation.packages.sprjsca.AUDIO_CD;
      java.lang.Object recoveredValue454;
      joinrecoveredValue65: {
if (((java.lang.Object)(recoveredValue63)) != ((java.lang.Object)(recoveredValue64))) {
         com.spire.presentation.packages.sprjsca recoveredValue66 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u203B_;
         com.spire.presentation.packages.sprjsca recoveredValue67 = com.spire.presentation.packages.sprjsca.AUDIO_FILE;
         com.spire.presentation.packages.spredz recoveredValue426;
         com.spire.presentation.packages.sprhfr recoveredValue427;
         joinrecoveredValue68: {
   if (((java.lang.Object)(recoveredValue66)) != ((java.lang.Object)(recoveredValue67))) {
            java.lang.Object recoveredValue69 = null;
            java.lang.Object recoveredValue70 = (java.lang.Object)((java.lang.Object)(recoveredValue69));
            com.spire.presentation.packages.spredz recoveredValue96;
            tryExitrecoveredValue71: {
      try {
               com.spire.presentation.ActiveSlide recoveredValue72 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
               com.spire.presentation.packages.sprnxy recoveredValue73 = ((com.spire.presentation.ActiveSlide)(recoveredValue72)).spr_u203B__u2591_();
               com.spire.presentation.packages.sprpcz recoveredValue74 = ((com.spire.presentation.packages.sprkyq)(recoveredValue73)).spr_u2022_;
               java.lang.String recoveredValue75 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/audio";
               com.spire.presentation.packages.sprfrca recoveredValue76 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2046_;
               java.lang.String recoveredValue77 = ((com.spire.presentation.packages.sprfrca)(recoveredValue76)).getPartName();
               com.spire.presentation.packages.spredz recoveredValue78 = ((com.spire.presentation.packages.sprpcz)(recoveredValue74)).spr_u2533__u2590_((java.lang.String)(recoveredValue75), (java.lang.String)(recoveredValue77));
               com.spire.presentation.packages.spredz recoveredValue79 = recoveredValue78;
               recoveredValue70 = (java.lang.Object)(recoveredValue79);
               recoveredValue96 = (com.spire.presentation.packages.spredz)(recoveredValue79);
               break tryExitrecoveredValue71;
            } catch (java.lang.Exception recoveredValue81) {
               java.lang.Object recoveredValue82 = recoveredValue70;
               ((java.lang.Exception)(recoveredValue81)).printStackTrace();
               com.spire.presentation.packages.sprhfr recoveredValue83 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
               com.spire.presentation.packages.sprowy recoveredValue84 = (com.spire.presentation.packages.sprowy)((java.lang.Object)(recoveredValue83));
               com.spire.presentation.packages.sprkyy recoveredValue85 = ((com.spire.presentation.packages.sprowy)(recoveredValue84)).spr_u2155__u2591_();
               com.spire.presentation.packages.sprbgz recoveredValue86 = ((com.spire.presentation.packages.sprkyy)(recoveredValue85)).spr_u25A5__u2590_();
               java.lang.String recoveredValue87 = "wavAudioFile";
               java.lang.String recoveredValue88 = "http://schemas.openxmlformats.org/drawingml/2006/main";
               com.spire.presentation.packages.sprhfr recoveredValue89 = ((com.spire.presentation.packages.sprbgz)(recoveredValue86)).spr_u2120__u253A_((java.lang.String)(recoveredValue87), (java.lang.String)(recoveredValue88));
               com.spire.presentation.packages.sprhfr recoveredValue90 = recoveredValue89;
               java.lang.String recoveredValue91 = "embed";
               java.lang.String recoveredValue92 = com.spire.presentation.packages.sprnxy.spr_u2020_;
               java.lang.String recoveredValue93 = ((com.spire.presentation.packages.spredz)(recoveredValue82)).spr_u2539__u2018_();
               java.lang.String recoveredValue94 = ((com.spire.presentation.packages.sprhfr)(recoveredValue89)).spr_u252E__u253B_((java.lang.String)(recoveredValue91), (java.lang.String)(recoveredValue92), (java.lang.String)(recoveredValue93));
               recoveredValue426 = (com.spire.presentation.packages.spredz)((com.spire.presentation.packages.spredz)(recoveredValue82));
   recoveredValue427 = (com.spire.presentation.packages.sprhfr)(recoveredValue90);
               break joinrecoveredValue68;
            }
            }
            com.spire.presentation.packages.sprhfr recoveredValue97 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
            com.spire.presentation.packages.sprowy recoveredValue98 = (com.spire.presentation.packages.sprowy)((java.lang.Object)(recoveredValue97));
            com.spire.presentation.packages.sprkyy recoveredValue99 = ((com.spire.presentation.packages.sprowy)(recoveredValue98)).spr_u2155__u2591_();
            com.spire.presentation.packages.sprbgz recoveredValue100 = ((com.spire.presentation.packages.sprkyy)(recoveredValue99)).spr_u25A5__u2590_();
            java.lang.String recoveredValue101 = "wavAudioFile";
            java.lang.String recoveredValue102 = "http://schemas.openxmlformats.org/drawingml/2006/main";
            com.spire.presentation.packages.sprhfr recoveredValue103 = ((com.spire.presentation.packages.sprbgz)(recoveredValue100)).spr_u2120__u253A_((java.lang.String)(recoveredValue101), (java.lang.String)(recoveredValue102));
            com.spire.presentation.packages.sprhfr recoveredValue104 = recoveredValue103;
            java.lang.String recoveredValue105 = "embed";
            java.lang.String recoveredValue106 = com.spire.presentation.packages.sprnxy.spr_u2020_;
            java.lang.String recoveredValue107 = ((com.spire.presentation.packages.spredz)(recoveredValue96)).spr_u2539__u2018_();
            java.lang.String recoveredValue108 = ((com.spire.presentation.packages.sprhfr)(recoveredValue103)).spr_u252E__u253B_((java.lang.String)(recoveredValue105), (java.lang.String)(recoveredValue106), (java.lang.String)(recoveredValue107));
            recoveredValue426 = (com.spire.presentation.packages.spredz)(recoveredValue96);
   recoveredValue427 = (com.spire.presentation.packages.sprhfr)(recoveredValue104);
            break joinrecoveredValue68;
         } else {
            java.lang.Object recoveredValue110 = null;
            com.spire.presentation.packages.sprfrca recoveredValue111 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2046_;
            com.spire.presentation.packages.spredz recoveredValue147;
            joinrecoveredValue112: {
      if (recoveredValue111 == null) {
               java.lang.Object recoveredValue113 = (java.lang.Object)((java.lang.Object)(recoveredValue110));
               com.spire.presentation.packages.spredz recoveredValue128;
               tryExitrecoveredValue114: {
         try {
                  com.spire.presentation.ActiveSlide recoveredValue115 = ((com.spire.presentation.packages.sprhjca)(this)).getParent();
                  com.spire.presentation.packages.sprnxy recoveredValue116 = ((com.spire.presentation.ActiveSlide)(recoveredValue115)).spr_u203B__u2591_();
                  com.spire.presentation.packages.sprpcz recoveredValue117 = ((com.spire.presentation.packages.sprnxy)(recoveredValue116)).spr_u322F__u20E0__u253B_();
                  java.lang.String recoveredValue118 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/audio";
                  java.lang.String recoveredValue119 = ((com.spire.presentation.packages.sprhjca)(this)).getFileName();
                  java.lang.String recoveredValue120 = com.spire.presentation.packages.spraqaa.spr_u2511__u25A5_((java.lang.String)(recoveredValue119));
                  com.spire.presentation.TriState recoveredValue121 = com.spire.presentation.TriState.TRUE;
                  com.spire.presentation.packages.spredz recoveredValue122 = ((com.spire.presentation.packages.sprpcz)(recoveredValue117)).spr_u2109__u258F_((java.lang.String)(recoveredValue118), (java.lang.String)(recoveredValue120), (com.spire.presentation.TriState)(recoveredValue121));
                  com.spire.presentation.packages.spredz recoveredValue123 = recoveredValue122;
                  recoveredValue113 = (java.lang.Object)(recoveredValue123);
                  recoveredValue128 = (com.spire.presentation.packages.spredz)(recoveredValue123);
                  break tryExitrecoveredValue114;
               } catch (java.lang.Exception recoveredValue125) {
                  java.lang.Object recoveredValue126 = recoveredValue113;
                  ((java.lang.Exception)(recoveredValue125)).printStackTrace();
                  recoveredValue147 = (com.spire.presentation.packages.spredz)((com.spire.presentation.packages.spredz)(recoveredValue126));
                  break joinrecoveredValue112;
               }
               }
               recoveredValue147 = (com.spire.presentation.packages.spredz)(recoveredValue128);
               break joinrecoveredValue112;
            } else {
               java.lang.Object recoveredValue130 = (java.lang.Object)((java.lang.Object)(recoveredValue110));
               com.spire.presentation.packages.spredz recoveredValue145;
               tryExitrecoveredValue131: {
         try {
                  com.spire.presentation.ActiveSlide recoveredValue132 = ((com.spire.presentation.packages.sprhjca)(this)).getParent();
                  com.spire.presentation.packages.sprnxy recoveredValue133 = ((com.spire.presentation.ActiveSlide)(recoveredValue132)).spr_u203B__u2591_();
                  com.spire.presentation.packages.sprpcz recoveredValue134 = ((com.spire.presentation.packages.sprnxy)(recoveredValue133)).spr_u322F__u20E0__u253B_();
                  java.lang.String recoveredValue135 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/audio";
                  com.spire.presentation.packages.sprfrca recoveredValue136 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2046_;
                  java.lang.String recoveredValue137 = ((com.spire.presentation.packages.sprfrca)(recoveredValue136)).getPartName();
                  com.spire.presentation.TriState recoveredValue138 = com.spire.presentation.TriState.FALSE;
                  com.spire.presentation.packages.spredz recoveredValue139 = ((com.spire.presentation.packages.sprpcz)(recoveredValue134)).spr_u2109__u258F_((java.lang.String)(recoveredValue135), (java.lang.String)(recoveredValue137), (com.spire.presentation.TriState)(recoveredValue138));
                  com.spire.presentation.packages.spredz recoveredValue140 = recoveredValue139;
                  recoveredValue130 = (java.lang.Object)(recoveredValue140);
                  recoveredValue145 = (com.spire.presentation.packages.spredz)(recoveredValue140);
                  break tryExitrecoveredValue131;
               } catch (java.lang.Exception recoveredValue142) {
                  java.lang.Object recoveredValue143 = recoveredValue130;
                  ((java.lang.Exception)(recoveredValue142)).printStackTrace();
                  recoveredValue147 = (com.spire.presentation.packages.spredz)((com.spire.presentation.packages.spredz)(recoveredValue143));
                  break joinrecoveredValue112;
               }
               }
               recoveredValue147 = (com.spire.presentation.packages.spredz)(recoveredValue145);
               break joinrecoveredValue112;
            }
            }
            com.spire.presentation.packages.sprhfr recoveredValue148 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
            com.spire.presentation.packages.sprowy recoveredValue149 = (com.spire.presentation.packages.sprowy)((java.lang.Object)(recoveredValue148));
            com.spire.presentation.packages.sprkyy recoveredValue150 = ((com.spire.presentation.packages.sprowy)(recoveredValue149)).spr_u2155__u2591_();
            com.spire.presentation.packages.sprbgz recoveredValue151 = ((com.spire.presentation.packages.sprkyy)(recoveredValue150)).spr_u25A5__u2590_();
            java.lang.String recoveredValue152 = "audioFile";
            java.lang.String recoveredValue153 = "http://schemas.openxmlformats.org/drawingml/2006/main";
            com.spire.presentation.packages.sprhfr recoveredValue154 = ((com.spire.presentation.packages.sprbgz)(recoveredValue151)).spr_u232D__u253B_((java.lang.String)(recoveredValue152), (java.lang.String)(recoveredValue153));
            com.spire.presentation.packages.sprhfr recoveredValue155 = recoveredValue154;
            java.lang.String recoveredValue156 = "link";
            java.lang.String recoveredValue157 = com.spire.presentation.packages.sprnxy.spr_u2020_;
            java.lang.String recoveredValue158 = ((com.spire.presentation.packages.spredz)(recoveredValue147)).spr_u2539__u2018_();
            java.lang.String recoveredValue159 = ((com.spire.presentation.packages.sprhfr)(recoveredValue155)).spr_u252E__u253B_((java.lang.String)(recoveredValue156), (java.lang.String)(recoveredValue157), (java.lang.String)(recoveredValue158));
            com.spire.presentation.packages.sprfrca recoveredValue160 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2046_;
            com.spire.presentation.packages.sprhfr recoveredValue371;
            joinrecoveredValue161: {
      if (recoveredValue160 == null) {
               com.spire.presentation.drawing.ExtensionList recoveredValue162 = ((com.spire.presentation.Shape)(this)).spr_u2243_;
               java.lang.String recoveredValue163 = "{DAA4B4D4-6D71-4841-9C94-3DE7FCFB9230}";
               com.spire.presentation.packages.sprhfr recoveredValue164 = ((com.spire.presentation.drawing.ExtensionList)(recoveredValue162)).spr_u253C__u253A_((java.lang.String)(recoveredValue163));
               com.spire.presentation.packages.sprhfr recoveredValue165 = recoveredValue164;
               if (recoveredValue164 == null) {
                  recoveredValue371 = (com.spire.presentation.packages.sprhfr)(recoveredValue165);
                  break joinrecoveredValue161;
               } else {
                  java.lang.String recoveredValue167 = "media";
                  java.lang.String recoveredValue168 = "http://schemas.microsoft.com/office/powerpoint/2010/main";
                  com.spire.presentation.packages.sprhfr recoveredValue169 = ((com.spire.presentation.packages.sprhfr)(recoveredValue165)).spr_u2120__u253A_((java.lang.String)(recoveredValue167), (java.lang.String)(recoveredValue168));
                  com.spire.presentation.packages.sprhfr recoveredValue170 = recoveredValue169;
                  if (recoveredValue169 == null) {
                     recoveredValue371 = (com.spire.presentation.packages.sprhfr)(recoveredValue165);
                     break joinrecoveredValue161;
                  } else {
                     java.lang.String recoveredValue172 = "embed";
                     java.lang.String recoveredValue173 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue170)).spr_u2510__u253B_((java.lang.String)(recoveredValue172), (java.lang.String)(recoveredValue173));
                     recoveredValue371 = (com.spire.presentation.packages.sprhfr)(recoveredValue165);
                     break joinrecoveredValue161;
                  }
               }
            } else {
               com.spire.presentation.drawing.ExtensionList recoveredValue175 = ((com.spire.presentation.Shape)(this)).spr_u2243_;
               java.lang.String recoveredValue176 = "{DAA4B4D4-6D71-4841-9C94-3DE7FCFB9230}";
               com.spire.presentation.packages.sprhfr recoveredValue177 = ((com.spire.presentation.drawing.ExtensionList)(recoveredValue175)).spr_u2440__u2539_((java.lang.String)(recoveredValue176));
               com.spire.presentation.packages.sprhfr recoveredValue178 = recoveredValue177;
               java.lang.String recoveredValue179 = "media";
               java.lang.String recoveredValue180 = "http://schemas.microsoft.com/office/powerpoint/2010/main";
               com.spire.presentation.packages.sprhfr recoveredValue181 = ((com.spire.presentation.packages.sprhfr)(recoveredValue177)).spr_u232D__u253B_((java.lang.String)(recoveredValue179), (java.lang.String)(recoveredValue180));
               com.spire.presentation.packages.sprhfr recoveredValue182 = recoveredValue181;
               tryExitrecoveredValue183: {
         try {
                  java.lang.String recoveredValue184 = "embed";
                  java.lang.String recoveredValue185 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
                  com.spire.presentation.ActiveSlide recoveredValue186 = ((com.spire.presentation.packages.sprhjca)(this)).getParent();
                  com.spire.presentation.packages.sprnxy recoveredValue187 = ((com.spire.presentation.ActiveSlide)(recoveredValue186)).spr_u203B__u2591_();
                  com.spire.presentation.packages.sprpcz recoveredValue188 = ((com.spire.presentation.packages.sprnxy)(recoveredValue187)).spr_u322F__u20E0__u253B_();
                  java.lang.String recoveredValue189 = "http://schemas.microsoft.com/office/2007/relationships/media";
                  com.spire.presentation.packages.sprfrca recoveredValue190 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2046_;
                  java.lang.String recoveredValue191 = ((com.spire.presentation.packages.sprfrca)(recoveredValue190)).getPartName();
                  com.spire.presentation.TriState recoveredValue192 = com.spire.presentation.TriState.FALSE;
                  com.spire.presentation.packages.spredz recoveredValue193 = ((com.spire.presentation.packages.sprpcz)(recoveredValue188)).spr_u2109__u258F_((java.lang.String)(recoveredValue189), (java.lang.String)(recoveredValue191), (com.spire.presentation.TriState)(recoveredValue192));
                  java.lang.String recoveredValue194 = ((com.spire.presentation.packages.spredz)(recoveredValue193)).spr_u2539__u2018_();
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue182)).spr_u250F__u253B_((java.lang.String)(recoveredValue184), (java.lang.String)(recoveredValue185), (java.lang.String)(recoveredValue194));
                  
                  break tryExitrecoveredValue183;
               } catch (java.lang.Exception recoveredValue196) {
                  ((java.lang.Exception)(recoveredValue196)).printStackTrace();
                  float recoveredValue197 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2013_;
                  int recoveredValue198 = (recoveredValue197 > 0.0F ? 1 : recoveredValue197 == 0.0F ? 0 : -1);
                  joinrecoveredValue199: {
            if (recoveredValue198 != 0) {
                     java.lang.String recoveredValue200 = "fade";
                     java.lang.String recoveredValue201 = "http://schemas.microsoft.com/office/powerpoint/2010/main";
                     com.spire.presentation.packages.sprhfr recoveredValue202 = ((com.spire.presentation.packages.sprhfr)(recoveredValue182)).spr_u232D__u253B_((java.lang.String)(recoveredValue200), (java.lang.String)(recoveredValue201));
                     com.spire.presentation.packages.sprhfr recoveredValue203 = recoveredValue202;
                     float recoveredValue204 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2013_;
                     int recoveredValue205 = (recoveredValue204 > 0.0F ? 1 : recoveredValue204 == 0.0F ? 0 : -1);
                     joinrecoveredValue206: {
               if (recoveredValue205 == 0) {
                        
                        break joinrecoveredValue206;
                     } else {
                        java.lang.String recoveredValue208 = "in";
                        float recoveredValue209 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2013_;
                        java.lang.String recoveredValue210 = java.lang.String.valueOf((float)(recoveredValue209));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue203)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue208), (java.lang.String)(recoveredValue210));
                        
                        break joinrecoveredValue206;
                     }
                     }
                     float recoveredValue212 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2022_;
                     int recoveredValue213 = (recoveredValue212 > 0.0F ? 1 : recoveredValue212 == 0.0F ? 0 : -1);
                     if (recoveredValue213 == 0) {
                        
                        break joinrecoveredValue199;
                     } else {
                        java.lang.String recoveredValue215 = "out";
                        float recoveredValue216 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2022_;
                        java.lang.String recoveredValue217 = java.lang.String.valueOf((float)(recoveredValue216));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue203)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue215), (java.lang.String)(recoveredValue217));
                        
                        break joinrecoveredValue199;
                     }
                  } else {
                     float recoveredValue219 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2022_;
                     int recoveredValue220 = (recoveredValue219 > 0.0F ? 1 : recoveredValue219 == 0.0F ? 0 : -1);
                     if (recoveredValue220 == 0) {
                        
                        break joinrecoveredValue199;
                     } else {
                        java.lang.String recoveredValue222 = "fade";
                        java.lang.String recoveredValue223 = "http://schemas.microsoft.com/office/powerpoint/2010/main";
                        com.spire.presentation.packages.sprhfr recoveredValue224 = ((com.spire.presentation.packages.sprhfr)(recoveredValue182)).spr_u232D__u253B_((java.lang.String)(recoveredValue222), (java.lang.String)(recoveredValue223));
                        com.spire.presentation.packages.sprhfr recoveredValue225 = recoveredValue224;
                        float recoveredValue226 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2013_;
                        int recoveredValue227 = (recoveredValue226 > 0.0F ? 1 : recoveredValue226 == 0.0F ? 0 : -1);
                        joinrecoveredValue228: {
                  if (recoveredValue227 == 0) {
                           
                           break joinrecoveredValue228;
                        } else {
                           java.lang.String recoveredValue230 = "in";
                           float recoveredValue231 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2013_;
                           java.lang.String recoveredValue232 = java.lang.String.valueOf((float)(recoveredValue231));
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue225)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue230), (java.lang.String)(recoveredValue232));
                           
                           break joinrecoveredValue228;
                        }
                        }
                        float recoveredValue234 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2022_;
                        int recoveredValue235 = (recoveredValue234 > 0.0F ? 1 : recoveredValue234 == 0.0F ? 0 : -1);
                        if (recoveredValue235 == 0) {
                           
                           break joinrecoveredValue199;
                        } else {
                           java.lang.String recoveredValue237 = "out";
                           float recoveredValue238 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2022_;
                           java.lang.String recoveredValue239 = java.lang.String.valueOf((float)(recoveredValue238));
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue225)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue237), (java.lang.String)(recoveredValue239));
                           
                           break joinrecoveredValue199;
                        }
                     }
                  }
                  }
                  float recoveredValue241 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u00A9_;
                  int recoveredValue242 = (recoveredValue241 > 0.0F ? 1 : recoveredValue241 == 0.0F ? 0 : -1);
                  if (recoveredValue242 != 0) {
                     java.lang.String recoveredValue243 = "trim";
                     java.lang.String recoveredValue244 = "http://schemas.microsoft.com/office/powerpoint/2010/main";
                     com.spire.presentation.packages.sprhfr recoveredValue245 = ((com.spire.presentation.packages.sprhfr)(recoveredValue182)).spr_u232D__u253B_((java.lang.String)(recoveredValue243), (java.lang.String)(recoveredValue244));
                     com.spire.presentation.packages.sprhfr recoveredValue246 = recoveredValue245;
                     float recoveredValue247 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u00A9_;
                     int recoveredValue248 = (recoveredValue247 > 0.0F ? 1 : recoveredValue247 == 0.0F ? 0 : -1);
                     joinrecoveredValue249: {
               if (recoveredValue248 == 0) {
                        
                        break joinrecoveredValue249;
                     } else {
                        java.lang.String recoveredValue251 = "st";
                        float recoveredValue252 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u00A9_;
                        java.lang.String recoveredValue253 = java.lang.String.valueOf((float)(recoveredValue252));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue246)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue251), (java.lang.String)(recoveredValue253));
                        
                        break joinrecoveredValue249;
                     }
                     }
                     float recoveredValue255 = ((com.spire.presentation.packages.sprhjca)(this)).spr_uFE3B_;
                     int recoveredValue256 = (recoveredValue255 > 0.0F ? 1 : recoveredValue255 == 0.0F ? 0 : -1);
                     if (recoveredValue256 == 0) {
                        recoveredValue371 = (com.spire.presentation.packages.sprhfr)(recoveredValue178);
                        break joinrecoveredValue161;
                     } else {
                        java.lang.String recoveredValue258 = "end";
                        float recoveredValue259 = ((com.spire.presentation.packages.sprhjca)(this)).spr_uFE3B_;
                        java.lang.String recoveredValue260 = java.lang.String.valueOf((float)(recoveredValue259));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue246)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue258), (java.lang.String)(recoveredValue260));
                        recoveredValue371 = (com.spire.presentation.packages.sprhfr)(recoveredValue178);
                        break joinrecoveredValue161;
                     }
                  } else {
                     float recoveredValue262 = ((com.spire.presentation.packages.sprhjca)(this)).spr_uFE3B_;
                     int recoveredValue263 = (recoveredValue262 > 0.0F ? 1 : recoveredValue262 == 0.0F ? 0 : -1);
                     if (recoveredValue263 == 0) {
                        recoveredValue371 = (com.spire.presentation.packages.sprhfr)(recoveredValue178);
                        break joinrecoveredValue161;
                     } else {
                        java.lang.String recoveredValue265 = "trim";
                        java.lang.String recoveredValue266 = "http://schemas.microsoft.com/office/powerpoint/2010/main";
                        com.spire.presentation.packages.sprhfr recoveredValue267 = ((com.spire.presentation.packages.sprhfr)(recoveredValue182)).spr_u232D__u253B_((java.lang.String)(recoveredValue265), (java.lang.String)(recoveredValue266));
                        com.spire.presentation.packages.sprhfr recoveredValue268 = recoveredValue267;
                        float recoveredValue269 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u00A9_;
                        int recoveredValue270 = (recoveredValue269 > 0.0F ? 1 : recoveredValue269 == 0.0F ? 0 : -1);
                        joinrecoveredValue271: {
                  if (recoveredValue270 == 0) {
                           
                           break joinrecoveredValue271;
                        } else {
                           java.lang.String recoveredValue273 = "st";
                           float recoveredValue274 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u00A9_;
                           java.lang.String recoveredValue275 = java.lang.String.valueOf((float)(recoveredValue274));
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue268)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue273), (java.lang.String)(recoveredValue275));
                           
                           break joinrecoveredValue271;
                        }
                        }
                        float recoveredValue277 = ((com.spire.presentation.packages.sprhjca)(this)).spr_uFE3B_;
                        int recoveredValue278 = (recoveredValue277 > 0.0F ? 1 : recoveredValue277 == 0.0F ? 0 : -1);
                        if (recoveredValue278 == 0) {
                           recoveredValue371 = (com.spire.presentation.packages.sprhfr)(recoveredValue178);
                           break joinrecoveredValue161;
                        } else {
                           java.lang.String recoveredValue280 = "end";
                           float recoveredValue281 = ((com.spire.presentation.packages.sprhjca)(this)).spr_uFE3B_;
                           java.lang.String recoveredValue282 = java.lang.String.valueOf((float)(recoveredValue281));
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue268)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue280), (java.lang.String)(recoveredValue282));
                           recoveredValue371 = (com.spire.presentation.packages.sprhfr)(recoveredValue178);
                           break joinrecoveredValue161;
                        }
                     }
                  }
               }
               }
               float recoveredValue284 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2013_;
               int recoveredValue285 = (recoveredValue284 > 0.0F ? 1 : recoveredValue284 == 0.0F ? 0 : -1);
               joinrecoveredValue286: {
         if (recoveredValue285 != 0) {
                  java.lang.String recoveredValue287 = "fade";
                  java.lang.String recoveredValue288 = "http://schemas.microsoft.com/office/powerpoint/2010/main";
                  com.spire.presentation.packages.sprhfr recoveredValue289 = ((com.spire.presentation.packages.sprhfr)(recoveredValue182)).spr_u232D__u253B_((java.lang.String)(recoveredValue287), (java.lang.String)(recoveredValue288));
                  com.spire.presentation.packages.sprhfr recoveredValue290 = recoveredValue289;
                  float recoveredValue291 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2013_;
                  int recoveredValue292 = (recoveredValue291 > 0.0F ? 1 : recoveredValue291 == 0.0F ? 0 : -1);
                  joinrecoveredValue293: {
            if (recoveredValue292 == 0) {
                     
                     break joinrecoveredValue293;
                  } else {
                     java.lang.String recoveredValue295 = "in";
                     float recoveredValue296 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2013_;
                     java.lang.String recoveredValue297 = java.lang.String.valueOf((float)(recoveredValue296));
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue290)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue295), (java.lang.String)(recoveredValue297));
                     
                     break joinrecoveredValue293;
                  }
                  }
                  float recoveredValue299 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2022_;
                  int recoveredValue300 = (recoveredValue299 > 0.0F ? 1 : recoveredValue299 == 0.0F ? 0 : -1);
                  if (recoveredValue300 == 0) {
                     
                     break joinrecoveredValue286;
                  } else {
                     java.lang.String recoveredValue302 = "out";
                     float recoveredValue303 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2022_;
                     java.lang.String recoveredValue304 = java.lang.String.valueOf((float)(recoveredValue303));
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue290)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue302), (java.lang.String)(recoveredValue304));
                     
                     break joinrecoveredValue286;
                  }
               } else {
                  float recoveredValue306 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2022_;
                  int recoveredValue307 = (recoveredValue306 > 0.0F ? 1 : recoveredValue306 == 0.0F ? 0 : -1);
                  if (recoveredValue307 == 0) {
                     
                     break joinrecoveredValue286;
                  } else {
                     java.lang.String recoveredValue309 = "fade";
                     java.lang.String recoveredValue310 = "http://schemas.microsoft.com/office/powerpoint/2010/main";
                     com.spire.presentation.packages.sprhfr recoveredValue311 = ((com.spire.presentation.packages.sprhfr)(recoveredValue182)).spr_u232D__u253B_((java.lang.String)(recoveredValue309), (java.lang.String)(recoveredValue310));
                     com.spire.presentation.packages.sprhfr recoveredValue312 = recoveredValue311;
                     float recoveredValue313 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2013_;
                     int recoveredValue314 = (recoveredValue313 > 0.0F ? 1 : recoveredValue313 == 0.0F ? 0 : -1);
                     joinrecoveredValue315: {
               if (recoveredValue314 == 0) {
                        
                        break joinrecoveredValue315;
                     } else {
                        java.lang.String recoveredValue317 = "in";
                        float recoveredValue318 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2013_;
                        java.lang.String recoveredValue319 = java.lang.String.valueOf((float)(recoveredValue318));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue312)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue317), (java.lang.String)(recoveredValue319));
                        
                        break joinrecoveredValue315;
                     }
                     }
                     float recoveredValue321 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2022_;
                     int recoveredValue322 = (recoveredValue321 > 0.0F ? 1 : recoveredValue321 == 0.0F ? 0 : -1);
                     if (recoveredValue322 == 0) {
                        
                        break joinrecoveredValue286;
                     } else {
                        java.lang.String recoveredValue324 = "out";
                        float recoveredValue325 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2022_;
                        java.lang.String recoveredValue326 = java.lang.String.valueOf((float)(recoveredValue325));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue312)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue324), (java.lang.String)(recoveredValue326));
                        
                        break joinrecoveredValue286;
                     }
                  }
               }
               }
               float recoveredValue328 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u00A9_;
               int recoveredValue329 = (recoveredValue328 > 0.0F ? 1 : recoveredValue328 == 0.0F ? 0 : -1);
               if (recoveredValue329 != 0) {
                  java.lang.String recoveredValue330 = "trim";
                  java.lang.String recoveredValue331 = "http://schemas.microsoft.com/office/powerpoint/2010/main";
                  com.spire.presentation.packages.sprhfr recoveredValue332 = ((com.spire.presentation.packages.sprhfr)(recoveredValue182)).spr_u232D__u253B_((java.lang.String)(recoveredValue330), (java.lang.String)(recoveredValue331));
                  com.spire.presentation.packages.sprhfr recoveredValue333 = recoveredValue332;
                  float recoveredValue334 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u00A9_;
                  int recoveredValue335 = (recoveredValue334 > 0.0F ? 1 : recoveredValue334 == 0.0F ? 0 : -1);
                  joinrecoveredValue336: {
            if (recoveredValue335 == 0) {
                     
                     break joinrecoveredValue336;
                  } else {
                     java.lang.String recoveredValue338 = "st";
                     float recoveredValue339 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u00A9_;
                     java.lang.String recoveredValue340 = java.lang.String.valueOf((float)(recoveredValue339));
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue333)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue338), (java.lang.String)(recoveredValue340));
                     
                     break joinrecoveredValue336;
                  }
                  }
                  float recoveredValue342 = ((com.spire.presentation.packages.sprhjca)(this)).spr_uFE3B_;
                  int recoveredValue343 = (recoveredValue342 > 0.0F ? 1 : recoveredValue342 == 0.0F ? 0 : -1);
                  if (recoveredValue343 == 0) {
                     recoveredValue371 = (com.spire.presentation.packages.sprhfr)(recoveredValue178);
                     break joinrecoveredValue161;
                  } else {
                     java.lang.String recoveredValue345 = "end";
                     float recoveredValue346 = ((com.spire.presentation.packages.sprhjca)(this)).spr_uFE3B_;
                     java.lang.String recoveredValue347 = java.lang.String.valueOf((float)(recoveredValue346));
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue333)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue345), (java.lang.String)(recoveredValue347));
                     recoveredValue371 = (com.spire.presentation.packages.sprhfr)(recoveredValue178);
                     break joinrecoveredValue161;
                  }
               } else {
                  float recoveredValue349 = ((com.spire.presentation.packages.sprhjca)(this)).spr_uFE3B_;
                  int recoveredValue350 = (recoveredValue349 > 0.0F ? 1 : recoveredValue349 == 0.0F ? 0 : -1);
                  if (recoveredValue350 == 0) {
                     recoveredValue371 = (com.spire.presentation.packages.sprhfr)(recoveredValue178);
                     break joinrecoveredValue161;
                  } else {
                     java.lang.String recoveredValue352 = "trim";
                     java.lang.String recoveredValue353 = "http://schemas.microsoft.com/office/powerpoint/2010/main";
                     com.spire.presentation.packages.sprhfr recoveredValue354 = ((com.spire.presentation.packages.sprhfr)(recoveredValue182)).spr_u232D__u253B_((java.lang.String)(recoveredValue352), (java.lang.String)(recoveredValue353));
                     com.spire.presentation.packages.sprhfr recoveredValue355 = recoveredValue354;
                     float recoveredValue356 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u00A9_;
                     int recoveredValue357 = (recoveredValue356 > 0.0F ? 1 : recoveredValue356 == 0.0F ? 0 : -1);
                     joinrecoveredValue358: {
               if (recoveredValue357 == 0) {
                        
                        break joinrecoveredValue358;
                     } else {
                        java.lang.String recoveredValue360 = "st";
                        float recoveredValue361 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u00A9_;
                        java.lang.String recoveredValue362 = java.lang.String.valueOf((float)(recoveredValue361));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue355)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue360), (java.lang.String)(recoveredValue362));
                        
                        break joinrecoveredValue358;
                     }
                     }
                     float recoveredValue364 = ((com.spire.presentation.packages.sprhjca)(this)).spr_uFE3B_;
                     int recoveredValue365 = (recoveredValue364 > 0.0F ? 1 : recoveredValue364 == 0.0F ? 0 : -1);
                     if (recoveredValue365 == 0) {
                        recoveredValue371 = (com.spire.presentation.packages.sprhfr)(recoveredValue178);
                        break joinrecoveredValue161;
                     } else {
                        java.lang.String recoveredValue367 = "end";
                        float recoveredValue368 = ((com.spire.presentation.packages.sprhjca)(this)).spr_uFE3B_;
                        java.lang.String recoveredValue369 = java.lang.String.valueOf((float)(recoveredValue368));
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue355)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue367), (java.lang.String)(recoveredValue369));
                        recoveredValue371 = (com.spire.presentation.packages.sprhfr)(recoveredValue178);
                        break joinrecoveredValue161;
                     }
                  }
               }
            }
            }
            java.lang.String recoveredValue372 = ((com.spire.presentation.packages.sprhjca)(this)).getFileName();
            if (recoveredValue372 == null) {
               com.spire.presentation.drawing.ExtensionList recoveredValue373 = ((com.spire.presentation.Shape)(this)).spr_u2243_;
               java.lang.String recoveredValue374 = "{DAA4B4D4-6D71-4841-9C94-3DE7FCFB9230}";
               com.spire.presentation.packages.sprhfr recoveredValue375 = ((com.spire.presentation.drawing.ExtensionList)(recoveredValue373)).spr_u253C__u253A_((java.lang.String)(recoveredValue374));
               com.spire.presentation.packages.sprhfr recoveredValue376 = recoveredValue375;
               if (recoveredValue375 == null) {
                  recoveredValue426 = (com.spire.presentation.packages.spredz)(recoveredValue147);
   recoveredValue427 = (com.spire.presentation.packages.sprhfr)(recoveredValue155);
                  break joinrecoveredValue68;
               } else {
                  java.lang.String recoveredValue378 = "media";
                  java.lang.String recoveredValue379 = "http://schemas.microsoft.com/office/powerpoint/2010/main";
                  com.spire.presentation.packages.sprhfr recoveredValue380 = ((com.spire.presentation.packages.sprhfr)(recoveredValue376)).spr_u2120__u253A_((java.lang.String)(recoveredValue378), (java.lang.String)(recoveredValue379));
                  com.spire.presentation.packages.sprhfr recoveredValue381 = recoveredValue380;
                  if (recoveredValue380 == null) {
                     recoveredValue426 = (com.spire.presentation.packages.spredz)(recoveredValue147);
   recoveredValue427 = (com.spire.presentation.packages.sprhfr)(recoveredValue155);
                     break joinrecoveredValue68;
                  } else {
                     java.lang.String recoveredValue383 = "link";
                     java.lang.String recoveredValue384 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
                     ((com.spire.presentation.packages.sprhfr)(recoveredValue381)).spr_u2510__u253B_((java.lang.String)(recoveredValue383), (java.lang.String)(recoveredValue384));
                     recoveredValue426 = (com.spire.presentation.packages.spredz)(recoveredValue147);
   recoveredValue427 = (com.spire.presentation.packages.sprhfr)(recoveredValue155);
                     break joinrecoveredValue68;
                  }
               }
            } else {
               java.lang.String recoveredValue386 = ((com.spire.presentation.packages.sprhjca)(this)).getFileName();
               int recoveredValue387 = ((java.lang.String)(recoveredValue386)).length();
               if (recoveredValue387 <= 0) {
                  com.spire.presentation.drawing.ExtensionList recoveredValue388 = ((com.spire.presentation.Shape)(this)).spr_u2243_;
                  java.lang.String recoveredValue389 = "{DAA4B4D4-6D71-4841-9C94-3DE7FCFB9230}";
                  com.spire.presentation.packages.sprhfr recoveredValue390 = ((com.spire.presentation.drawing.ExtensionList)(recoveredValue388)).spr_u253C__u253A_((java.lang.String)(recoveredValue389));
                  com.spire.presentation.packages.sprhfr recoveredValue391 = recoveredValue390;
                  if (recoveredValue390 == null) {
                     recoveredValue426 = (com.spire.presentation.packages.spredz)(recoveredValue147);
   recoveredValue427 = (com.spire.presentation.packages.sprhfr)(recoveredValue155);
                     break joinrecoveredValue68;
                  } else {
                     java.lang.String recoveredValue393 = "media";
                     java.lang.String recoveredValue394 = "http://schemas.microsoft.com/office/powerpoint/2010/main";
                     com.spire.presentation.packages.sprhfr recoveredValue395 = ((com.spire.presentation.packages.sprhfr)(recoveredValue391)).spr_u2120__u253A_((java.lang.String)(recoveredValue393), (java.lang.String)(recoveredValue394));
                     com.spire.presentation.packages.sprhfr recoveredValue396 = recoveredValue395;
                     if (recoveredValue395 == null) {
                        recoveredValue426 = (com.spire.presentation.packages.spredz)(recoveredValue147);
   recoveredValue427 = (com.spire.presentation.packages.sprhfr)(recoveredValue155);
                        break joinrecoveredValue68;
                     } else {
                        java.lang.String recoveredValue398 = "link";
                        java.lang.String recoveredValue399 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue396)).spr_u2510__u253B_((java.lang.String)(recoveredValue398), (java.lang.String)(recoveredValue399));
                        recoveredValue426 = (com.spire.presentation.packages.spredz)(recoveredValue147);
   recoveredValue427 = (com.spire.presentation.packages.sprhfr)(recoveredValue155);
                        break joinrecoveredValue68;
                     }
                  }
               } else {
                  com.spire.presentation.drawing.ExtensionList recoveredValue401 = ((com.spire.presentation.Shape)(this)).spr_u2243_;
                  java.lang.String recoveredValue402 = "{DAA4B4D4-6D71-4841-9C94-3DE7FCFB9230}";
                  com.spire.presentation.packages.sprhfr recoveredValue403 = ((com.spire.presentation.drawing.ExtensionList)(recoveredValue401)).spr_u253C__u253A_((java.lang.String)(recoveredValue402));
                  com.spire.presentation.packages.sprhfr recoveredValue404 = recoveredValue403;
                  if (recoveredValue403 == null) {
                     recoveredValue426 = (com.spire.presentation.packages.spredz)(recoveredValue147);
   recoveredValue427 = (com.spire.presentation.packages.sprhfr)(recoveredValue155);
                     break joinrecoveredValue68;
                  } else {
                     java.lang.String recoveredValue406 = "media";
                     java.lang.String recoveredValue407 = "http://schemas.microsoft.com/office/powerpoint/2010/main";
                     com.spire.presentation.packages.sprhfr recoveredValue408 = ((com.spire.presentation.packages.sprhfr)(recoveredValue404)).spr_u2120__u253A_((java.lang.String)(recoveredValue406), (java.lang.String)(recoveredValue407));
                     com.spire.presentation.packages.sprhfr recoveredValue409 = recoveredValue408;
                     tryExitrecoveredValue410: {
               try {
                        java.lang.String recoveredValue411 = "link";
                        java.lang.String recoveredValue412 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
                        com.spire.presentation.ActiveSlide recoveredValue413 = ((com.spire.presentation.packages.sprhjca)(this)).getParent();
                        com.spire.presentation.packages.sprnxy recoveredValue414 = ((com.spire.presentation.ActiveSlide)(recoveredValue413)).spr_u203B__u2591_();
                        com.spire.presentation.packages.sprpcz recoveredValue415 = ((com.spire.presentation.packages.sprnxy)(recoveredValue414)).spr_u322F__u20E0__u253B_();
                        java.lang.String recoveredValue416 = "http://schemas.microsoft.com/office/2007/relationships/media";
                        java.lang.String recoveredValue417 = ((com.spire.presentation.packages.sprhjca)(this)).getFileName();
                        java.lang.String recoveredValue418 = com.spire.presentation.packages.spraqaa.spr_u2511__u25A5_((java.lang.String)(recoveredValue417));
                        com.spire.presentation.TriState recoveredValue419 = com.spire.presentation.TriState.TRUE;
                        com.spire.presentation.packages.spredz recoveredValue420 = ((com.spire.presentation.packages.sprpcz)(recoveredValue415)).spr_u2109__u258F_((java.lang.String)(recoveredValue416), (java.lang.String)(recoveredValue418), (com.spire.presentation.TriState)(recoveredValue419));
                        java.lang.String recoveredValue421 = ((com.spire.presentation.packages.spredz)(recoveredValue420)).spr_u2539__u2018_();
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue409)).spr_u250F__u253B_((java.lang.String)(recoveredValue411), (java.lang.String)(recoveredValue412), (java.lang.String)(recoveredValue421));
                        
                        break tryExitrecoveredValue410;
                     } catch (java.lang.Exception recoveredValue423) {
                        ((java.lang.Exception)(recoveredValue423)).printStackTrace();
                        recoveredValue426 = (com.spire.presentation.packages.spredz)(recoveredValue147);
   recoveredValue427 = (com.spire.presentation.packages.sprhfr)(recoveredValue155);
                        break joinrecoveredValue68;
                     }
                     }
                     recoveredValue426 = (com.spire.presentation.packages.spredz)(recoveredValue147);
   recoveredValue427 = (com.spire.presentation.packages.sprhfr)(recoveredValue155);
                     break joinrecoveredValue68;
                  }
               }
            }
         }
         }
         recoveredValue454 = (java.lang.Object)(recoveredValue426);
         break joinrecoveredValue65;
      } else {
         java.lang.String recoveredValue429 = "st";
         java.lang.String recoveredValue430 = "http://schemas.openxmlformats.org/drawingml/2006/main";
         com.spire.presentation.packages.sprhfr recoveredValue431 = ((com.spire.presentation.packages.sprhfr)(recoveredValue62)).spr_u232D__u253B_((java.lang.String)(recoveredValue429), (java.lang.String)(recoveredValue430));
         com.spire.presentation.packages.sprhfr recoveredValue432 = recoveredValue431;
         java.lang.String recoveredValue433 = "end";
         java.lang.String recoveredValue434 = "time";
         java.lang.String recoveredValue435 = "track";
         java.lang.String recoveredValue436 = "";
         com.spire.presentation.AudioCD recoveredValue437 = ((com.spire.presentation.packages.sprhjca)(this)).getAudioCd();
         int recoveredValue438 = ((com.spire.presentation.AudioCD)(recoveredValue437)).getStartTrack();
         ((com.spire.presentation.packages.sprhfr)(recoveredValue432)).spr_u3027__u253B_((java.lang.String)(recoveredValue435), (java.lang.String)(recoveredValue436), (int)(recoveredValue438));
         java.lang.String recoveredValue439 = "";
         com.spire.presentation.AudioCD recoveredValue440 = ((com.spire.presentation.packages.sprhjca)(this)).getAudioCd();
         int recoveredValue441 = ((com.spire.presentation.AudioCD)(recoveredValue440)).getStartTime();
         ((com.spire.presentation.packages.sprhfr)(recoveredValue432)).spr_u3027__u253B_((java.lang.String)(recoveredValue434), (java.lang.String)(recoveredValue439), (int)(recoveredValue441));
         java.lang.String recoveredValue442 = "http://schemas.openxmlformats.org/drawingml/2006/main";
         com.spire.presentation.packages.sprhfr recoveredValue443 = ((com.spire.presentation.packages.sprhfr)(recoveredValue62)).spr_u232D__u253B_((java.lang.String)(recoveredValue433), (java.lang.String)(recoveredValue442));
         com.spire.presentation.packages.sprhfr recoveredValue444 = recoveredValue443;
         java.lang.String recoveredValue445 = "time";
         java.lang.String recoveredValue446 = "track";
         java.lang.String recoveredValue447 = "";
         com.spire.presentation.AudioCD recoveredValue448 = ((com.spire.presentation.packages.sprhjca)(this)).getAudioCd();
         int recoveredValue449 = ((com.spire.presentation.AudioCD)(recoveredValue448)).getEndTrack();
         ((com.spire.presentation.packages.sprhfr)(recoveredValue444)).spr_u3027__u253B_((java.lang.String)(recoveredValue446), (java.lang.String)(recoveredValue447), (int)(recoveredValue449));
         java.lang.String recoveredValue450 = "";
         com.spire.presentation.AudioCD recoveredValue451 = ((com.spire.presentation.packages.sprhjca)(this)).getAudioCd();
         int recoveredValue452 = ((com.spire.presentation.AudioCD)(recoveredValue451)).getEndTime();
         ((com.spire.presentation.packages.sprhfr)(recoveredValue444)).spr_u3027__u253B_((java.lang.String)(recoveredValue445), (java.lang.String)(recoveredValue450), (int)(recoveredValue452));
         recoveredValue454 = (java.lang.Object)(recoveredValue444);
         break joinrecoveredValue65;
      }
      }
      com.spire.presentation.ActiveSlide recoveredValue455 = ((com.spire.presentation.packages.sprhjca)(this)).getSlide();
      com.spire.presentation.ActiveSlide recoveredValue456 = recoveredValue455;
      long recoveredValue457 = com.spire.presentation.packages.sprhjca.spr_u258C__u2157_((com.spire.presentation.ActiveSlide)(recoveredValue455));
      long recoveredValue458 = recoveredValue457;
      com.spire.presentation.packages.sprcfr recoveredValue460 = new com.spire.presentation.packages.sprcfr();
      com.spire.presentation.packages.sprcfr recoveredValue461 = recoveredValue460;
      long recoveredValue462 = (recoveredValue458 + 1L);
      long recoveredValue463 = recoveredValue462;
      ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue461)).spr_u232B_ = recoveredValue462;
      com.spire.presentation.TriState recoveredValue464 = com.spire.presentation.TriState.TRUE;
      ((com.spire.presentation.packages.sprcfr)(recoveredValue461)).spr_u2026_ = recoveredValue464;
      com.spire.presentation.packages.sprfyq recoveredValue465 = com.spire.presentation.packages.sprfyq.spr_u203C_;
      ((com.spire.presentation.packages.sprcfr)(recoveredValue461)).spr_u2031_ = recoveredValue465;
      com.spire.presentation.packages.sprgwq recoveredValue466 = com.spire.presentation.packages.sprgwq.spr_u203C_;
      ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue461)).spr_u2030_ = recoveredValue466;
      com.spire.presentation.packages.sprler recoveredValue467 = com.spire.presentation.packages.sprler.spr_u2031_;
      ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue461)).spr_u232C_ = recoveredValue467;
      java.lang.String recoveredValue468 = "cancelBubble";
      ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue461)).spr_u2018_ = recoveredValue468;
      boolean recoveredValue469 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2026_;
      joinrecoveredValue470: {
if ((recoveredValue469 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprtfr recoveredValue471 = com.spire.presentation.packages.sprtfr.spr_u00B6_;
         ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue461)).spr_uFE3B_ = recoveredValue471;
         
         break joinrecoveredValue470;
      } else {
         com.spire.presentation.packages.sprtfr recoveredValue473 = com.spire.presentation.packages.sprtfr.spr_u201D_;
         ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue461)).spr_uFE3B_ = recoveredValue473;
         
         break joinrecoveredValue470;
      }
      }
      ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue461)).spr_u222E_ = 1.0F;
      ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue461)).spr_u2013_ = 0.0F;
      ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue461)).spr_u2042_ = 0.0F;
      boolean recoveredValue475 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2026_;
      joinrecoveredValue476: {
if ((recoveredValue475 ? 1 : 0) != 0) {
         
         break joinrecoveredValue476;
      } else {
         com.spire.presentation.packages.sprfdr recoveredValue479 = new com.spire.presentation.packages.sprfdr();
         com.spire.presentation.packages.sprfdr recoveredValue480 = recoveredValue479;
         com.spire.presentation.packages.sproer recoveredValue481 = com.spire.presentation.packages.sproer.spr_u201D_;
         ((com.spire.presentation.packages.sprfdr)(recoveredValue480)).spr_u2026_ = recoveredValue481;
         ((com.spire.presentation.packages.sprfdr)(recoveredValue480)).spr_u2020_ = 0.0F;
         com.spire.presentation.packages.sprcyq recoveredValue482 = ((com.spire.presentation.packages.sprfdr)(recoveredValue480)).spr_u201D_;
         com.spire.presentation.packages.sprbfr recoveredValue483 = com.spire.presentation.packages.sprbfr.spr_u00B6_;
         ((com.spire.presentation.packages.sprcyq)(recoveredValue482)).spr_u2019_ = recoveredValue483;
         com.spire.presentation.packages.sprcyq recoveredValue484 = ((com.spire.presentation.packages.sprfdr)(recoveredValue480)).spr_u201D_;
         long recoveredValue485 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2120__u253E_();
         java.lang.String recoveredValue486 = java.lang.String.valueOf((long)(recoveredValue485));
         ((com.spire.presentation.packages.sprcyq)(recoveredValue484)).spr_u2013_ = recoveredValue486;
         com.spire.presentation.packages.sprvfr recoveredValue487 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue461)).spr_u2019_;
         int recoveredValue488 = ((com.spire.presentation.packages.sprvfr)(recoveredValue487)).spr_u2159__u2539_((com.spire.presentation.packages.sprfdr)(recoveredValue480));
         
         break joinrecoveredValue476;
      }
      }
      com.spire.presentation.packages.sprfdr recoveredValue491 = new com.spire.presentation.packages.sprfdr();
      com.spire.presentation.packages.sprfdr recoveredValue492 = recoveredValue491;
      com.spire.presentation.packages.sproer recoveredValue493 = com.spire.presentation.packages.sproer.spr_u2018_;
      ((com.spire.presentation.packages.sprfdr)(recoveredValue492)).spr_u2026_ = recoveredValue493;
      ((com.spire.presentation.packages.sprfdr)(recoveredValue492)).spr_u2020_ = 0.0F;
      com.spire.presentation.ActiveSlide recoveredValue494 = ((com.spire.presentation.Shape)(this)).spr_u203B_;
      com.spire.presentation.packages.sprnxy recoveredValue495 = ((com.spire.presentation.ActiveSlide)(recoveredValue494)).spr_u203B__u2591_();
      com.spire.presentation.packages.sprnxy recoveredValue496 = recoveredValue495;
      java.lang.String recoveredValue497 = com.spire.presentation.packages.sprenz.spr_u201C_;
      java.lang.String recoveredValue498 = recoveredValue497;
      com.spire.presentation.packages.sprhfr recoveredValue499 = ((com.spire.presentation.packages.sprnxy)(recoveredValue496)).spr_u252F__u253B_();
      java.lang.String recoveredValue500 = ((com.spire.presentation.packages.sprhfr)(recoveredValue499)).spr_u233E__u253B_((java.lang.String)(recoveredValue498));
      java.lang.String recoveredValue501 = "rtn";
      com.spire.presentation.packages.sprqwq recoveredValue502 = ((com.spire.presentation.packages.sprnxy)(recoveredValue496)).createElement((java.lang.String)(recoveredValue500), (java.lang.String)(recoveredValue501), (java.lang.String)(recoveredValue498));
      com.spire.presentation.packages.sprhfr recoveredValue503 = (com.spire.presentation.packages.sprhfr)((java.lang.Object)(recoveredValue502));
      ((com.spire.presentation.packages.sprfdr)(recoveredValue492)).spr_u203C_ = recoveredValue503;
      com.spire.presentation.packages.sprhfr recoveredValue504 = ((com.spire.presentation.packages.sprfdr)(recoveredValue492)).spr_u203C_;
      ((com.spire.presentation.packages.sprhfr)(recoveredValue504)).spr_u2157__u253B_();
      com.spire.presentation.packages.sprhfr recoveredValue505 = ((com.spire.presentation.packages.sprfdr)(recoveredValue492)).spr_u203C_;
      java.lang.String recoveredValue506 = "val";
      java.lang.String recoveredValue507 = "all";
      ((com.spire.presentation.packages.sprhfr)(recoveredValue505)).spr_uFE3C__u253B_((java.lang.String)(recoveredValue506), (java.lang.String)(recoveredValue507));
      com.spire.presentation.packages.sprcyq recoveredValue508 = ((com.spire.presentation.packages.sprfdr)(recoveredValue492)).spr_u201D_;
      com.spire.presentation.packages.sprbfr recoveredValue509 = com.spire.presentation.packages.sprbfr.spr_u2026_;
      ((com.spire.presentation.packages.sprcyq)(recoveredValue508)).spr_u2019_ = recoveredValue509;
      ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue461)).spr_u2122_ = recoveredValue492;
      long recoveredValue510 = (recoveredValue463 + 1L);
      long recoveredValue511 = recoveredValue510;
      this.spr_u246B__u2158_((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue461), (long)(recoveredValue510));
      com.spire.presentation.packages.sprfdr recoveredValue513 = new com.spire.presentation.packages.sprfdr();
      com.spire.presentation.packages.sprfdr recoveredValue514 = recoveredValue513;
      ((com.spire.presentation.packages.sprfdr)(recoveredValue513)).spr_u2020_ = 0.0F;
      com.spire.presentation.packages.sproer recoveredValue515 = com.spire.presentation.packages.sproer.spr_u201D_;
      ((com.spire.presentation.packages.sprfdr)(recoveredValue513)).spr_u2026_ = recoveredValue515;
      com.spire.presentation.packages.sprcyq recoveredValue516 = ((com.spire.presentation.packages.sprfdr)(recoveredValue513)).spr_u201D_;
      com.spire.presentation.packages.sprbfr recoveredValue517 = com.spire.presentation.packages.sprbfr.spr_u00B6_;
      ((com.spire.presentation.packages.sprcyq)(recoveredValue516)).spr_u2019_ = recoveredValue517;
      com.spire.presentation.packages.sprcyq recoveredValue518 = ((com.spire.presentation.packages.sprfdr)(recoveredValue513)).spr_u201D_;
      long recoveredValue519 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2120__u253E_();
      java.lang.String recoveredValue520 = java.lang.String.valueOf((long)(recoveredValue519));
      ((com.spire.presentation.packages.sprcyq)(recoveredValue518)).spr_u2013_ = recoveredValue520;
      boolean recoveredValue521 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2026_;
      joinrecoveredValue522: {
if ((recoveredValue521 ? 1 : 0) != 0) {
         com.spire.presentation.packages.sproer recoveredValue523 = com.spire.presentation.packages.sproer.spr_u203C_;
         ((com.spire.presentation.packages.sprfdr)(recoveredValue514)).spr_u2026_ = recoveredValue523;
         com.spire.presentation.packages.sprcyq recoveredValue524 = ((com.spire.presentation.packages.sprfdr)(recoveredValue514)).spr_u201D_;
         com.spire.presentation.packages.sprbfr recoveredValue525 = com.spire.presentation.packages.sprbfr.spr_u201D_;
         ((com.spire.presentation.packages.sprcyq)(recoveredValue524)).spr_u2019_ = recoveredValue525;
         
         break joinrecoveredValue522;
      } else {
         com.spire.presentation.packages.sproer recoveredValue527 = com.spire.presentation.packages.sproer.spr_u201D_;
         ((com.spire.presentation.packages.sprfdr)(recoveredValue514)).spr_u2026_ = recoveredValue527;
         com.spire.presentation.packages.sprcyq recoveredValue528 = ((com.spire.presentation.packages.sprfdr)(recoveredValue514)).spr_u201D_;
         com.spire.presentation.packages.sprbfr recoveredValue529 = com.spire.presentation.packages.sprbfr.spr_u00B6_;
         ((com.spire.presentation.packages.sprcyq)(recoveredValue528)).spr_u2019_ = recoveredValue529;
         com.spire.presentation.packages.sprcyq recoveredValue530 = ((com.spire.presentation.packages.sprfdr)(recoveredValue514)).spr_u201D_;
         long recoveredValue531 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2120__u253E_();
         java.lang.String recoveredValue532 = java.lang.String.valueOf((long)(recoveredValue531));
         ((com.spire.presentation.packages.sprcyq)(recoveredValue530)).spr_u2013_ = recoveredValue532;
         
         break joinrecoveredValue522;
      }
      }
      com.spire.presentation.packages.sprvfr recoveredValue534 = ((com.spire.presentation.packages.sprcfr)(recoveredValue461)).spr_u2020_;
      int recoveredValue535 = ((com.spire.presentation.packages.sprvfr)(recoveredValue534)).spr_u2159__u2539_((com.spire.presentation.packages.sprfdr)(recoveredValue514));
      com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue537 = new com.spire.presentation.drawing.timeline.TimeNodeAudioEx();
      com.spire.presentation.drawing.timeline.TimeNodeAudioEx recoveredValue538 = recoveredValue537;
      com.spire.presentation.AudioPlayMode recoveredValue539 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2019_;
      com.spire.presentation.AudioPlayMode recoveredValue540 = com.spire.presentation.AudioPlayMode.PRESENTATION;
      joinrecoveredValue541: {
if (((java.lang.Object)(recoveredValue539)) == ((java.lang.Object)(recoveredValue540))) {
         ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue538)).spr_u2031_ = 999L;
         
         break joinrecoveredValue541;
      } else {
         boolean recoveredValue543 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2026_;
         if ((recoveredValue543 ? 1 : 0) == 0) {
            
            break joinrecoveredValue541;
         } else {
            ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue538)).spr_u2031_ = 999L;
            
            break joinrecoveredValue541;
         }
      }
      }
      com.spire.presentation.packages.sprbyq recoveredValue546 = ((com.spire.presentation.ActiveSlide)(recoveredValue456)).spr_u2042_;
      com.spire.presentation.drawing.timeline.TimeNodes recoveredValue547 = ((com.spire.presentation.packages.sprbyq)(recoveredValue546)).spr_u253D__u2539_();
      com.spire.presentation.drawing.timeline.TimeNode recoveredValue548 = ((com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue547)).get((int)(0));
      com.spire.presentation.drawing.timeline.TimeNodes recoveredValue549 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue548)).getChildNodes();
      int recoveredValue550 = ((com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue549)).spr_u2538__u253A_((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue461));
      com.spire.presentation.packages.sprbyq recoveredValue551 = ((com.spire.presentation.ActiveSlide)(recoveredValue456)).spr_u2042_;
      com.spire.presentation.drawing.timeline.TimeNodes recoveredValue552 = ((com.spire.presentation.packages.sprbyq)(recoveredValue551)).spr_u253D__u2539_();
      com.spire.presentation.drawing.timeline.TimeNode recoveredValue553 = ((com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue552)).get((int)(0));
      com.spire.presentation.drawing.timeline.TimeNodes recoveredValue554 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue553)).getChildNodes();
      int recoveredValue555 = ((com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue554)).spr_u2538__u253A_((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538));
      long recoveredValue556 = (recoveredValue511 + 1L);
      long recoveredValue557 = recoveredValue556;
      long recoveredValue558 = (recoveredValue556 & 4294967295L);
      ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u232B_ = recoveredValue558;
      ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u222E_ = 1.0F;
      ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u2013_ = 0.0F;
      ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u2042_ = 0.0F;
      ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u2022_ = ((0 & 1) != 0);
      com.spire.presentation.packages.sprcdr recoveredValue559 = com.spire.presentation.packages.sprcdr.spr_u2031_;
      ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u201C_ = recoveredValue559;
      ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u00AC_ = java.lang.Float.intBitsToFloat(2143289344);
      com.spire.presentation.packages.sprler recoveredValue560 = com.spire.presentation.packages.sprler.spr_u2031_;
      ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u232C_ = recoveredValue560;
      boolean recoveredValue561 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2026_;
      int recoveredValue567;
      joinrecoveredValue562: {
if ((recoveredValue561 ? 1 : 0) == 0) {
         boolean recoveredValue563 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2581__u2026_();
         if ((recoveredValue563 ? 1 : 0) != 0) {
            recoveredValue567 = (int)(0);
            break joinrecoveredValue562;
         } else {
            recoveredValue567 = (int)(1);
            break joinrecoveredValue562;
         }
      } else {
         recoveredValue567 = (int)(0);
         break joinrecoveredValue562;
      }
      }
      ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue538)).spr_u201D_ = ((recoveredValue567 & 1) != 0);
      com.spire.presentation.AudioVolumeType recoveredValue568 = ((com.spire.presentation.packages.sprhjca)(this)).getVolume();
      int recoveredValue569 = ((com.spire.presentation.AudioVolumeType)(recoveredValue568)).getValue();
      com.spire.presentation.AudioVolumeType recoveredValue570 = com.spire.presentation.AudioVolumeType.MUTE;
      int recoveredValue571 = ((com.spire.presentation.AudioVolumeType)(recoveredValue570)).getValue();
      joinrecoveredValue572: {
if (recoveredValue569 != recoveredValue571) {
         
         break joinrecoveredValue572;
      } else {
         ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue538)).spr_u2026_ = ((1 & 1) != 0);
         
         break joinrecoveredValue572;
      }
      }
      com.spire.presentation.AudioVolumeType recoveredValue575 = ((com.spire.presentation.packages.sprhjca)(this)).getVolume();
      int recoveredValue576 = ((com.spire.presentation.AudioVolumeType)(recoveredValue575)).getValue();
      com.spire.presentation.AudioVolumeType recoveredValue577 = com.spire.presentation.AudioVolumeType.MIXED;
      int recoveredValue578 = ((com.spire.presentation.AudioVolumeType)(recoveredValue577)).getValue();
      joinrecoveredValue579: {
if (recoveredValue576 == recoveredValue578) {
         
         break joinrecoveredValue579;
      } else {
         float[] recoveredValue581 = com.spire.presentation.packages.sprhjca.spr_u2122_;
         com.spire.presentation.AudioVolumeType recoveredValue582 = ((com.spire.presentation.packages.sprhjca)(this)).getVolume();
         int recoveredValue583 = ((com.spire.presentation.AudioVolumeType)(recoveredValue582)).getValue();
         float recoveredValue584 = recoveredValue581[recoveredValue583];
         ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue538)).spr_u2018_ = recoveredValue584;
         
         break joinrecoveredValue579;
      }
      }
      boolean recoveredValue586 = ((com.spire.presentation.packages.sprhjca)(this)).isLoop();
      float recoveredValue590;
      joinrecoveredValue587: {
if ((recoveredValue586 ? 1 : 0) == 0) {
         recoveredValue590 = (float)(1.0F);
         break joinrecoveredValue587;
      } else {
         recoveredValue590 = (float)(java.lang.Float.intBitsToFloat(2139095040));
         break joinrecoveredValue587;
      }
      }
      ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u2046_ = recoveredValue590;
      com.spire.presentation.TriState recoveredValue591 = com.spire.presentation.TriState.FALSE;
      ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u203C_ = recoveredValue591;
      com.spire.presentation.packages.sprcyq recoveredValue592 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue538)).spr_u2020_;
      com.spire.presentation.packages.sprbfr recoveredValue593 = com.spire.presentation.packages.sprbfr.spr_u00B6_;
      ((com.spire.presentation.packages.sprcyq)(recoveredValue592)).spr_u2019_ = recoveredValue593;
      com.spire.presentation.packages.sprcyq recoveredValue594 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue538)).spr_u2020_;
      long recoveredValue595 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2120__u253E_();
      java.lang.String recoveredValue596 = java.lang.Long.toString((long)(recoveredValue595));
      ((com.spire.presentation.packages.sprcyq)(recoveredValue594)).spr_u2013_ = recoveredValue596;
      com.spire.presentation.packages.sprvfr recoveredValue597 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u2019_;
      com.spire.presentation.packages.sprfdr recoveredValue599 = new com.spire.presentation.packages.sprfdr();
      int recoveredValue600 = ((com.spire.presentation.packages.sprvfr)(recoveredValue597)).spr_u2159__u2539_((com.spire.presentation.packages.sprfdr)(recoveredValue599));
      com.spire.presentation.packages.sprvfr recoveredValue601 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u2019_;
      com.spire.presentation.packages.sprfdr recoveredValue602 = ((com.spire.presentation.packages.sprvfr)(recoveredValue601)).spr_u2534_((int)(0));
      ((com.spire.presentation.packages.sprfdr)(recoveredValue602)).spr_u2020_ = java.lang.Float.intBitsToFloat(2139095040);
      com.spire.presentation.packages.sprvfr recoveredValue603 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u2019_;
      com.spire.presentation.packages.sprfdr recoveredValue604 = ((com.spire.presentation.packages.sprvfr)(recoveredValue603)).spr_u2534_((int)(0));
      com.spire.presentation.packages.sprcyq recoveredValue605 = ((com.spire.presentation.packages.sprfdr)(recoveredValue604)).spr_u201D_;
      com.spire.presentation.packages.sprbfr recoveredValue606 = com.spire.presentation.packages.sprbfr.spr_u2026_;
      ((com.spire.presentation.packages.sprcyq)(recoveredValue605)).spr_u2019_ = recoveredValue606;
      boolean recoveredValue607 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2026_;
      joinrecoveredValue608: {
if ((recoveredValue607 ? 1 : 0) == 0) {
         
         break joinrecoveredValue608;
      } else {
         ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue538)).spr_u201D_ = ((0 & 1) != 0);
         ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u2046_ = java.lang.Float.intBitsToFloat(2139095040);
         
         break joinrecoveredValue608;
      }
      }
      int recoveredValue611 = 0;
      com.spire.presentation.packages.sprjsca recoveredValue612 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u203B_;
      com.spire.presentation.packages.sprjsca recoveredValue613 = com.spire.presentation.packages.sprjsca.AUDIO_CD;
      int recoveredValue635;
      joinrecoveredValue614: {
if (((java.lang.Object)(recoveredValue612)) == ((java.lang.Object)(recoveredValue613))) {
         recoveredValue635 = (int)(recoveredValue611);
         break joinrecoveredValue614;
      } else {
         com.spire.presentation.packages.sprvfr recoveredValue616 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u232D_;
         com.spire.presentation.packages.sprfdr recoveredValue618 = new com.spire.presentation.packages.sprfdr();
         int recoveredValue619 = ((com.spire.presentation.packages.sprvfr)(recoveredValue616)).spr_u2159__u2539_((com.spire.presentation.packages.sprfdr)(recoveredValue618));
         com.spire.presentation.packages.sprvfr recoveredValue620 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u232D_;
         com.spire.presentation.packages.sprfdr recoveredValue621 = ((com.spire.presentation.packages.sprvfr)(recoveredValue620)).spr_u2534_((int)(recoveredValue611));
         ((com.spire.presentation.packages.sprfdr)(recoveredValue621)).spr_u2020_ = 0.0F;
         com.spire.presentation.packages.sprvfr recoveredValue622 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u232D_;
         com.spire.presentation.packages.sprfdr recoveredValue623 = ((com.spire.presentation.packages.sprvfr)(recoveredValue622)).spr_u2534_((int)(recoveredValue611));
         com.spire.presentation.packages.sprcyq recoveredValue624 = ((com.spire.presentation.packages.sprfdr)(recoveredValue623)).spr_u201D_;
         com.spire.presentation.packages.sprbfr recoveredValue625 = com.spire.presentation.packages.sprbfr.spr_u201D_;
         ((com.spire.presentation.packages.sprcyq)(recoveredValue624)).spr_u2019_ = recoveredValue625;
         boolean recoveredValue626 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2026_;
         joinrecoveredValue627: {
   if ((recoveredValue626 ? 1 : 0) != 0) {
            
            break joinrecoveredValue627;
         } else {
            com.spire.presentation.packages.sprvfr recoveredValue629 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u232D_;
            com.spire.presentation.packages.sprfdr recoveredValue630 = ((com.spire.presentation.packages.sprvfr)(recoveredValue629)).spr_u2534_((int)(recoveredValue611));
            com.spire.presentation.packages.sproer recoveredValue631 = com.spire.presentation.packages.sproer.spr_u203C_;
            ((com.spire.presentation.packages.sprfdr)(recoveredValue630)).spr_u2026_ = recoveredValue631;
            
            break joinrecoveredValue627;
         }
         }
         int recoveredValue633 = recoveredValue611 + (1);
         recoveredValue635 = (int)(recoveredValue633);
         break joinrecoveredValue614;
      }
      }
      com.spire.presentation.packages.sprvfr recoveredValue636 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u232D_;
      com.spire.presentation.packages.sprfdr recoveredValue638 = new com.spire.presentation.packages.sprfdr();
      int recoveredValue639 = ((com.spire.presentation.packages.sprvfr)(recoveredValue636)).spr_u2159__u2539_((com.spire.presentation.packages.sprfdr)(recoveredValue638));
      com.spire.presentation.packages.sprvfr recoveredValue640 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u232D_;
      com.spire.presentation.packages.sprfdr recoveredValue641 = ((com.spire.presentation.packages.sprvfr)(recoveredValue640)).spr_u2534_((int)(recoveredValue635));
      ((com.spire.presentation.packages.sprfdr)(recoveredValue641)).spr_u2020_ = 0.0F;
      com.spire.presentation.packages.sprvfr recoveredValue642 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u232D_;
      com.spire.presentation.packages.sprfdr recoveredValue643 = ((com.spire.presentation.packages.sprvfr)(recoveredValue642)).spr_u2534_((int)(recoveredValue635));
      com.spire.presentation.packages.sprcyq recoveredValue644 = ((com.spire.presentation.packages.sprfdr)(recoveredValue643)).spr_u201D_;
      com.spire.presentation.packages.sprbfr recoveredValue645 = com.spire.presentation.packages.sprbfr.spr_u201D_;
      ((com.spire.presentation.packages.sprcyq)(recoveredValue644)).spr_u2019_ = recoveredValue645;
      boolean recoveredValue646 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2026_;
      joinrecoveredValue647: {
if ((recoveredValue646 ? 1 : 0) != 0) {
         
         break joinrecoveredValue647;
      } else {
         com.spire.presentation.packages.sprvfr recoveredValue649 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u232D_;
         com.spire.presentation.packages.sprfdr recoveredValue650 = ((com.spire.presentation.packages.sprvfr)(recoveredValue649)).spr_u2534_((int)(recoveredValue635));
         com.spire.presentation.packages.sproer recoveredValue651 = com.spire.presentation.packages.sproer.spr_u2026_;
         ((com.spire.presentation.packages.sprfdr)(recoveredValue650)).spr_u2026_ = recoveredValue651;
         
         break joinrecoveredValue647;
      }
      }
      int recoveredValue653 = recoveredValue635 + (1);
      com.spire.presentation.packages.sprvfr recoveredValue654 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u232D_;
      com.spire.presentation.packages.sprfdr recoveredValue656 = new com.spire.presentation.packages.sprfdr();
      int recoveredValue657 = ((com.spire.presentation.packages.sprvfr)(recoveredValue654)).spr_u2159__u2539_((com.spire.presentation.packages.sprfdr)(recoveredValue656));
      com.spire.presentation.packages.sprvfr recoveredValue658 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u232D_;
      com.spire.presentation.packages.sprfdr recoveredValue659 = ((com.spire.presentation.packages.sprvfr)(recoveredValue658)).spr_u2534_((int)(recoveredValue653));
      ((com.spire.presentation.packages.sprfdr)(recoveredValue659)).spr_u2020_ = 0.0F;
      com.spire.presentation.packages.sprvfr recoveredValue660 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u232D_;
      com.spire.presentation.packages.sprfdr recoveredValue661 = ((com.spire.presentation.packages.sprvfr)(recoveredValue660)).spr_u2534_((int)(recoveredValue653));
      com.spire.presentation.packages.sprcyq recoveredValue662 = ((com.spire.presentation.packages.sprfdr)(recoveredValue661)).spr_u201D_;
      com.spire.presentation.packages.sprbfr recoveredValue663 = com.spire.presentation.packages.sprbfr.spr_u201D_;
      ((com.spire.presentation.packages.sprcyq)(recoveredValue662)).spr_u2019_ = recoveredValue663;
      com.spire.presentation.packages.sprvfr recoveredValue664 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue538)).spr_u232D_;
      com.spire.presentation.packages.sprfdr recoveredValue665 = ((com.spire.presentation.packages.sprvfr)(recoveredValue664)).spr_u2534_((int)(recoveredValue653));
      com.spire.presentation.packages.sproer recoveredValue666 = com.spire.presentation.packages.sproer.spr_u00B6_;
      ((com.spire.presentation.packages.sprfdr)(recoveredValue665)).spr_u2026_ = recoveredValue666;
      super.spr_u232C__u2540_((com.spire.presentation.packages.sprdpz)(arg0));
      return;
   }

   @Override
   public void spr_u2593__u2026_/* $VF was: spr▓… */(boolean i) {
      this.spr_u2021_ = (boolean)i;
   }

   @Override
   public float getTrimFromEnd() {
      return this.spr_uFE3B_;
   }

   public static void spr_u25A1__u2157_/* $VF was: spr□⅗ */(TimeNode timenode, long[] along) {
      along[0] = timenode.spr_u232B_;

      Iterator a;
      for (Iterator iterator1 = a = timenode.getChildNodes().iterator(); iterator1.hasNext(); iterator1 = a) {
         spr_u25A1__u2157_/* $VF was: spr□⅗ */((TimeNode)a.next(), along);
      }
   }

   @Override
   public String getFileName() {
      return !this.isEmbedded() && this.spr_u203B_ != sprjsca.AUDIO_CD ? this.spr_u2031_ : "";
   }

   @Override
   public void setFileName(String s) throws Exception {
      if (!this.isEmbedded() && this.spr_u203B_ != sprjsca.AUDIO_CD) {
         this.spr_u2031_ = s;
         this.spr_u203C_ = sprazia.spr_u2579__u2326__uFEFF__u2014_/* $VF was: spr╹⌦﻿— */(this.spr_u2031_);
      }
   }

   public static sprtfr spr_u2535__u2157_/* $VF was: spr┵⅗ */(TimeNode timenode) {
      TimeNode timenode1 = null;
      TimeNode timenode2 = timenode;

      while (true) {
         TimeNode timenode3 = null;
         TimeNode[] atimenode1 = new TimeNode[1];
         boolean flag = true;
         atimenode1[0] = timenode3;
         TimeNode[] atimenode = atimenode1;
         spr_u252D__u2157_/* $VF was: spr┭⅗ */(timenode2, sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(sprdbr.class), atimenode);
         timenode3 = atimenode[0];
         if (timenode3 == null) {
            return timenode1 != null ? timenode1.spr_uFE3B_ : sprtfr.spr_u2018_;
         }

         timenode2 = timenode3;
         timenode1 = timenode3;
      }
   }

   @Override
   public void isLoop(boolean i) {
      this.spr_u201C_ = (boolean)i;
   }

   @Override
   public AudioVolumeType getVolume() {
      return this.spr_u2018_;
   }

   @Override
   public IAudioData getData() {
      return this.spr_u2046_;
   }

   public sprhjca(ShapeCollection shapecollection, sprksaa sprksaa, sprgoca sprgoca) throws Exception {
      super(shapecollection, sprksaa, sprgoca);
      sprhjca sprhjca;
      sprvyy sprvyy;
      spryyy spryyy;
      sprvuy sprvuy;
      sprhez sprhez;
      int k;
      label82: {
         this.spr_u2031_ = "";
         this.spr_u203C_ = "";
         this.spr_u203B_ = sprjsca.NONE;
         this.spr_u2018_ = AudioVolumeType.MIXED;
         this.spr_u2020_ = new AudioCD();
         int i = 0;
         sprvyy = null;
         spryyy = null;
         sprvuy = null;
         sprhez = null;
         sprjoaa a;
         if (sprksaa != null
            && sprksaa.spr_u25CF__u258A_/* $VF was: spr●▊ */() != null
            && sprksaa.spr_u25CF__u258A_/* $VF was: spr●▊ */().spr_u21C6__u258B_/* $VF was: spr⇆▋ */() != null
            && (a = sprksaa.spr_u25CF__u258A_/* $VF was: spr●▊ */()) != null) {
            if (a.spr_u21C6__u258B_/* $VF was: spr⇆▋ */() != null) {
               int ax = (int)(sprksaa.spr_u25CF__u258A_/* $VF was: spr●▊ */().spr_u21C6__u258B_/* $VF was: spr⇆▋ */().spr_u2517__u21C6_/* $VF was: spr┗⇆ */() & 4294967295L);
               sprydz axx;
               if ((axx = sprgoca.spr_u00B6_.spr_u2031_.spr_u25D1__u2588_/* $VF was: spr◑█ */()) != null) {
                  sprrys axxx;
                  if ((axxx = axx.spr_u2328__u2590_/* $VF was: spr⌨▐ */(ax)) != null) {
                     sprvyy = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(axxx, sprvyy.class);
                     spryyy = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(axxx, spryyy.class);
                     i = sprvyy == null && spryyy == null ? 0 : 1;
                  } else if ((sprvuy = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(axx.spr_u2594__u258F_/* $VF was: spr▔▏ */(ax), sprvuy.class)) != null) {
                     i = 1;
                  } else {
                     i = (sprhez = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(axx.spr_u2504__u2590_/* $VF was: spr┄▐ */(ax), sprhez.class)) != null ? 1 : 0;
                  }
               }
            }

            sproxy sproxy = null;
            if (a.spr_u25D1__u2589_/* $VF was: spr◑▉ */() != null) {
               sproxy = a.spr_u25D1__u2589_/* $VF was: spr◑▉ */().spr_u2446__u2590_/* $VF was: spr⑆▐ */();
            }

            if (sproxy != null) {
               this.spr_u2019_ = (sproxy.spr_u2528__u21C7_/* $VF was: spr┨⇇ */() & 4294967295L & 4L) == 0L ? AudioPlayMode.ON_CLICK : AudioPlayMode.AUTO;
               k = i;
               break label82;
            }

            this.spr_u2019_ = AudioPlayMode.ON_CLICK;
         }

         k = i;
      }

      if (k == 0) {
         throw new sprftaa(sprywa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001de:z>72d{y4c{v57\u001ab?~49"));
      }

      sprnaz sprnaz;
      sprnaz = null;
      label61:
      if (sprvyy != null) {
         sprnaz = sprvyy.spr_u233C__u00A7_/* $VF was: spr⌼§ */();
         this.spr_u203C_ = "";
         this.spr_u2031_ = "";

         try {
            spryry spryry = sprgoca.spr_u00B6_
               .spr_u2031_
               .spr_u2554__u2588_/* $VF was: spr╔█ */()
               .spr_u2539__u2586_/* $VF was: spr┹▆ */(sprvyy.spr_u25CF__u258F_/* $VF was: spr●▏ */().spr_u2551__u2586_/* $VF was: spr║▆ */());
            this.spr_u2046_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
               this.getPresentation()
                  .spr_u2547__u2154_/* $VF was: spr╇⅔ */()
                  .spr_u322B__u20E1__u2154_/* $VF was: spr㈫⃡⅔ */()
                  .append(spryry.spr_u25A6__u258F_/* $VF was: spr▦▏ */().spr_u2522__u2590_/* $VF was: spr┢▐ */()),
               sprfrca.class
            );
            this.spr_u203B_ = sprjsca.WAV_AUDIO_FILE;
         } catch (Exception exception) {
            sprhjca = this;
            spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception);
            break label61;
         }

         sprhjca = this;
      } else if (spryyy != null) {
         sprnaz = spryyy.spr_u233C__u00A7_/* $VF was: spr⌼§ */();
         sprhjca = this;
         this.setFileName(spryyy.spr_u254B__u2590_/* $VF was: spr╋▐ */());
         this.spr_u203B_ = sprjsca.AUDIO_FILE;
      } else if (sprhez != null) {
         sprnaz = sprhez.spr_u233C__u00A7_/* $VF was: spr⌼§ */();
         sprvcz sprvcz = sprhez.spr_u2534__u2589_/* $VF was: spr┴▉ */();
         sprhjca = this;
         this.getAudioCd().setStartTrack(sprvcz.spr_u25A1__u2588_/* $VF was: spr□█ */());
         this.getAudioCd().setStartTime(sprvcz.spr_u2327__u2532_/* $VF was: spr⌧┲ */());
         this.getAudioCd().setEndTrack(sprvcz.spr_u2013__u2589_/* $VF was: spr–▉ */());
         this.getAudioCd().setEndTime(sprvcz.spr_u2447__u2532_/* $VF was: spr⑇┲ */());
         this.spr_u203B_ = sprjsca.AUDIO_CD;
      } else {
         sprnaz = sprvuy.spr_u233C__u00A7_/* $VF was: spr⌼§ */();
         sprhjca = this;
         this.setFileName(sprvuy.spr_u254B__u2590_/* $VF was: spr╋▐ */());
         this.spr_u203B_ = sprjsca.AUDIO_FILE;
      }

      sprhjca.spr_u201C_ = sprnaz.spr_u222F__u2590_/* $VF was: spr∯▐ */();
      this.setClick(ClickHyperlink.spr_u21C7__u2157_/* $VF was: spr⇇⅗ */());
      this.spr_u2018_ = AudioVolumeType.MEDIUM;
   }

   @Override
   public AudioPlayMode getPlayMode() {
      return this.spr_u2019_;
   }

   @Override
   public void setFadeInDuration(float f) {
      this.spr_u2013_ = f;
   }

   public static long spr_u258C__u2157_/* $VF was: spr▌⅗ */(ActiveSlide activeslide) {
      long i = 0L;
      Iterator a;
      Iterator iterator1 = a = activeslide.spr_u2042_.spr_u253D__u2539_/* $VF was: spr┽┹ */().iterator();

      while (iterator1.hasNext()) {
         TimeNode timenode = (TimeNode)a.next();
         long[] along1 = new long[1];
         boolean flag = true;
         along1[0] = i;
         long[] ax = along1;
         iterator1 = a;
         spr_u25A1__u2157_/* $VF was: spr□⅗ */(timenode, ax);
         i = ax[0];
      }

      return i;
   }

   public static int spr_u2509__u2158_/* $VF was: spr┉⅘ */(TimeNode timenode) {
      TimeNode timenode1 = null;
      TimeNode[] atimenode1 = new TimeNode[1];
      boolean flag = true;
      atimenode1[0] = timenode1;
      TimeNode[] atimenode = atimenode1;
      spr_u252D__u2157_/* $VF was: spr┭⅗ */(timenode, sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(sprdvq.class), atimenode);
      timenode1 = atimenode[0];
      return Integer.parseInt(((sprdvq)timenode1).spr_u2026_.spr_u2013_);
   }

   @Override
   public boolean isLoop() {
      return this.spr_u201C_;
   }

   @Override
   public void setTrimFromEnd(float f) {
      this.spr_uFE3B_ = f;
   }

   private void spr_u246B__u2158_(com.spire.presentation.drawing.timeline.TimeNode arg0, long arg1) {
      long recoveredValue0 = arg1;
      long recoveredValue1 = (arg1 + 3L);
      long recoveredValue2 = recoveredValue1;
      com.spire.presentation.drawing.timeline.TimeNode recoveredValue3 = (com.spire.presentation.drawing.timeline.TimeNode)(arg0);
      long recoveredValue4 = (long)(recoveredValue0);
      long recoveredValue5 = (long)(recoveredValue0);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = (recoveredValue5 > recoveredValue2 ? 1 : recoveredValue5 == recoveredValue2 ? 0 : -1);
         if (recoveredValue7 > 0) {
            return;
         } else {
            int recoveredValue8 = (recoveredValue4 > recoveredValue2 ? 1 : recoveredValue4 == recoveredValue2 ? 0 : -1);
            if (recoveredValue8 != 0) {
               com.spire.presentation.packages.sprdbr recoveredValue10 = new com.spire.presentation.packages.sprdbr();
               com.spire.presentation.packages.sprdbr recoveredValue11 = recoveredValue10;
               ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue11)).spr_u232B_ = recoveredValue4;
               com.spire.presentation.packages.sprler recoveredValue12 = com.spire.presentation.packages.sprler.spr_u2031_;
               ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue11)).spr_u232C_ = recoveredValue12;
               ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue11)).spr_u222E_ = 1.0F;
               ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue11)).spr_u2013_ = 0.0F;
               ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue11)).spr_u2042_ = 0.0F;
               com.spire.presentation.packages.sprvfr recoveredValue13 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue11)).spr_u2019_;
               com.spire.presentation.packages.sprfdr recoveredValue15 = new com.spire.presentation.packages.sprfdr();
               int recoveredValue16 = ((com.spire.presentation.packages.sprvfr)(recoveredValue13)).spr_u2159__u2539_((com.spire.presentation.packages.sprfdr)(recoveredValue15));
               com.spire.presentation.packages.sprvfr recoveredValue17 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue11)).spr_u2019_;
               com.spire.presentation.packages.sprfdr recoveredValue18 = ((com.spire.presentation.packages.sprvfr)(recoveredValue17)).spr_u2534_((int)(0));
               ((com.spire.presentation.packages.sprfdr)(recoveredValue18)).spr_u2020_ = 0.0F;
               com.spire.presentation.packages.sprvfr recoveredValue19 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue11)).spr_u2019_;
               com.spire.presentation.packages.sprfdr recoveredValue20 = ((com.spire.presentation.packages.sprvfr)(recoveredValue19)).spr_u2534_((int)(0));
               com.spire.presentation.packages.sprcyq recoveredValue21 = ((com.spire.presentation.packages.sprfdr)(recoveredValue20)).spr_u201D_;
               com.spire.presentation.packages.sprbfr recoveredValue22 = com.spire.presentation.packages.sprbfr.spr_u2026_;
               ((com.spire.presentation.packages.sprcyq)(recoveredValue21)).spr_u2019_ = recoveredValue22;
               long recoveredValue23 = (recoveredValue2 - 1L);
               int recoveredValue24 = (recoveredValue4 > recoveredValue23 ? 1 : recoveredValue4 == recoveredValue23 ? 0 : -1);
               if (recoveredValue24 != 0) {
                  int recoveredValue25 = (recoveredValue4 > recoveredValue2 ? 1 : recoveredValue4 == recoveredValue2 ? 0 : -1);
                  if (recoveredValue25 != 0) {
                     com.spire.presentation.drawing.timeline.TimeNodes recoveredValue26 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue3)).getChildNodes();
                     int recoveredValue27 = ((com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue26)).spr_u2538__u253A_((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue11));
                     com.spire.presentation.packages.sprdbr recoveredValue28 = recoveredValue11;
                     long recoveredValue29 = (recoveredValue4 + 1L);
                     long recoveredValue30 = recoveredValue29;
                     com.spire.presentation.drawing.timeline.TimeNode recoveredValue31 = (com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue28);
                     long recoveredValue32 = (long)(recoveredValue30);
                     long recoveredValue33 = (long)(recoveredValue30);
                     recoveredValue3 = recoveredValue31;
                     recoveredValue4 = recoveredValue32;
                     recoveredValue5 = recoveredValue33;
                     continue looprecoveredValue6;
                  } else {
                     com.spire.presentation.packages.sprdvq recoveredValue34 = (com.spire.presentation.packages.sprdvq)((java.lang.Object)(recoveredValue11));
                     java.lang.String recoveredValue35 = "playFrom(0.0)";
                     ((com.spire.presentation.packages.sprdvq)(recoveredValue34)).spr_u2031_ = recoveredValue35;
                     com.spire.presentation.packages.sprowq recoveredValue36 = com.spire.presentation.packages.sprowq.spr_u2018_;
                     ((com.spire.presentation.packages.sprdvq)(recoveredValue34)).spr_u201D_ = recoveredValue36;
                     com.spire.presentation.packages.sprcyq recoveredValue37 = ((com.spire.presentation.packages.spragr)(recoveredValue34)).spr_u2026_;
                     com.spire.presentation.packages.sprbfr recoveredValue38 = com.spire.presentation.packages.sprbfr.spr_u00B6_;
                     ((com.spire.presentation.packages.sprcyq)(recoveredValue37)).spr_u2019_ = recoveredValue38;
                     com.spire.presentation.packages.sprcyq recoveredValue39 = ((com.spire.presentation.packages.spragr)(recoveredValue34)).spr_u2026_;
                     long recoveredValue40 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2120__u253E_();
                     java.lang.String recoveredValue41 = java.lang.String.valueOf((long)(recoveredValue40));
                     ((com.spire.presentation.packages.sprcyq)(recoveredValue39)).spr_u2013_ = recoveredValue41;
                     com.spire.presentation.drawing.timeline.TimeNodes recoveredValue42 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue3)).getChildNodes();
                     int recoveredValue43 = ((com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue42)).spr_u2538__u253A_((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue11));
                     com.spire.presentation.packages.sprdbr recoveredValue44 = recoveredValue11;
                     long recoveredValue45 = (recoveredValue4 + 1L);
                     long recoveredValue46 = recoveredValue45;
                     com.spire.presentation.drawing.timeline.TimeNode recoveredValue47 = (com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue44);
                     long recoveredValue48 = (long)(recoveredValue46);
                     long recoveredValue49 = (long)(recoveredValue46);
                     recoveredValue3 = recoveredValue47;
                     recoveredValue4 = recoveredValue48;
                     recoveredValue5 = recoveredValue49;
                     continue looprecoveredValue6;
                  }
               } else {
                  ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue11)).spr_u2026_ = 2147483649L;
                  ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue11)).spr_u00A7_ = 2147483649L;
                  com.spire.presentation.packages.sproxq recoveredValue50 = com.spire.presentation.packages.sproxq.spr_u2026_;
                  ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue11)).spr_u2327_ = recoveredValue50;
                  boolean recoveredValue51 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2026_;
                  if ((recoveredValue51 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprtfr recoveredValue52 = com.spire.presentation.packages.sprtfr.spr_u2031_;
                     ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue11)).spr_uFE3B_ = recoveredValue52;
                     int recoveredValue53 = (recoveredValue4 > recoveredValue2 ? 1 : recoveredValue4 == recoveredValue2 ? 0 : -1);
                     if (recoveredValue53 != 0) {
                        com.spire.presentation.drawing.timeline.TimeNodes recoveredValue54 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue3)).getChildNodes();
                        int recoveredValue55 = ((com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue54)).spr_u2538__u253A_((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue11));
                        com.spire.presentation.packages.sprdbr recoveredValue56 = recoveredValue11;
                        long recoveredValue57 = (recoveredValue4 + 1L);
                        long recoveredValue58 = recoveredValue57;
                        com.spire.presentation.drawing.timeline.TimeNode recoveredValue59 = (com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue56);
                        long recoveredValue60 = (long)(recoveredValue58);
                        long recoveredValue61 = (long)(recoveredValue58);
                        recoveredValue3 = recoveredValue59;
                        recoveredValue4 = recoveredValue60;
                        recoveredValue5 = recoveredValue61;
                        continue looprecoveredValue6;
                     } else {
                        com.spire.presentation.packages.sprdvq recoveredValue62 = (com.spire.presentation.packages.sprdvq)((java.lang.Object)(recoveredValue11));
                        java.lang.String recoveredValue63 = "playFrom(0.0)";
                        ((com.spire.presentation.packages.sprdvq)(recoveredValue62)).spr_u2031_ = recoveredValue63;
                        com.spire.presentation.packages.sprowq recoveredValue64 = com.spire.presentation.packages.sprowq.spr_u2018_;
                        ((com.spire.presentation.packages.sprdvq)(recoveredValue62)).spr_u201D_ = recoveredValue64;
                        com.spire.presentation.packages.sprcyq recoveredValue65 = ((com.spire.presentation.packages.spragr)(recoveredValue62)).spr_u2026_;
                        com.spire.presentation.packages.sprbfr recoveredValue66 = com.spire.presentation.packages.sprbfr.spr_u00B6_;
                        ((com.spire.presentation.packages.sprcyq)(recoveredValue65)).spr_u2019_ = recoveredValue66;
                        com.spire.presentation.packages.sprcyq recoveredValue67 = ((com.spire.presentation.packages.spragr)(recoveredValue62)).spr_u2026_;
                        long recoveredValue68 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2120__u253E_();
                        java.lang.String recoveredValue69 = java.lang.String.valueOf((long)(recoveredValue68));
                        ((com.spire.presentation.packages.sprcyq)(recoveredValue67)).spr_u2013_ = recoveredValue69;
                        com.spire.presentation.drawing.timeline.TimeNodes recoveredValue70 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue3)).getChildNodes();
                        int recoveredValue71 = ((com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue70)).spr_u2538__u253A_((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue11));
                        com.spire.presentation.packages.sprdbr recoveredValue72 = recoveredValue11;
                        long recoveredValue73 = (recoveredValue4 + 1L);
                        long recoveredValue74 = recoveredValue73;
                        com.spire.presentation.drawing.timeline.TimeNode recoveredValue75 = (com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue72);
                        long recoveredValue76 = (long)(recoveredValue74);
                        long recoveredValue77 = (long)(recoveredValue74);
                        recoveredValue3 = recoveredValue75;
                        recoveredValue4 = recoveredValue76;
                        recoveredValue5 = recoveredValue77;
                        continue looprecoveredValue6;
                     }
                  } else {
                     com.spire.presentation.packages.sprtfr recoveredValue78 = com.spire.presentation.packages.sprtfr.spr_u00AE_;
                     ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue11)).spr_uFE3B_ = recoveredValue78;
                     int recoveredValue79 = (recoveredValue4 > recoveredValue2 ? 1 : recoveredValue4 == recoveredValue2 ? 0 : -1);
                     if (recoveredValue79 != 0) {
                        com.spire.presentation.drawing.timeline.TimeNodes recoveredValue80 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue3)).getChildNodes();
                        int recoveredValue81 = ((com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue80)).spr_u2538__u253A_((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue11));
                        com.spire.presentation.packages.sprdbr recoveredValue82 = recoveredValue11;
                        long recoveredValue83 = (recoveredValue4 + 1L);
                        long recoveredValue84 = recoveredValue83;
                        com.spire.presentation.drawing.timeline.TimeNode recoveredValue85 = (com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue82);
                        long recoveredValue86 = (long)(recoveredValue84);
                        long recoveredValue87 = (long)(recoveredValue84);
                        recoveredValue3 = recoveredValue85;
                        recoveredValue4 = recoveredValue86;
                        recoveredValue5 = recoveredValue87;
                        continue looprecoveredValue6;
                     } else {
                        com.spire.presentation.packages.sprdvq recoveredValue88 = (com.spire.presentation.packages.sprdvq)((java.lang.Object)(recoveredValue11));
                        java.lang.String recoveredValue89 = "playFrom(0.0)";
                        ((com.spire.presentation.packages.sprdvq)(recoveredValue88)).spr_u2031_ = recoveredValue89;
                        com.spire.presentation.packages.sprowq recoveredValue90 = com.spire.presentation.packages.sprowq.spr_u2018_;
                        ((com.spire.presentation.packages.sprdvq)(recoveredValue88)).spr_u201D_ = recoveredValue90;
                        com.spire.presentation.packages.sprcyq recoveredValue91 = ((com.spire.presentation.packages.spragr)(recoveredValue88)).spr_u2026_;
                        com.spire.presentation.packages.sprbfr recoveredValue92 = com.spire.presentation.packages.sprbfr.spr_u00B6_;
                        ((com.spire.presentation.packages.sprcyq)(recoveredValue91)).spr_u2019_ = recoveredValue92;
                        com.spire.presentation.packages.sprcyq recoveredValue93 = ((com.spire.presentation.packages.spragr)(recoveredValue88)).spr_u2026_;
                        long recoveredValue94 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2120__u253E_();
                        java.lang.String recoveredValue95 = java.lang.String.valueOf((long)(recoveredValue94));
                        ((com.spire.presentation.packages.sprcyq)(recoveredValue93)).spr_u2013_ = recoveredValue95;
                        com.spire.presentation.drawing.timeline.TimeNodes recoveredValue96 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue3)).getChildNodes();
                        int recoveredValue97 = ((com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue96)).spr_u2538__u253A_((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue11));
                        com.spire.presentation.packages.sprdbr recoveredValue98 = recoveredValue11;
                        long recoveredValue99 = (recoveredValue4 + 1L);
                        long recoveredValue100 = recoveredValue99;
                        com.spire.presentation.drawing.timeline.TimeNode recoveredValue101 = (com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue98);
                        long recoveredValue102 = (long)(recoveredValue100);
                        long recoveredValue103 = (long)(recoveredValue100);
                        recoveredValue3 = recoveredValue101;
                        recoveredValue4 = recoveredValue102;
                        recoveredValue5 = recoveredValue103;
                        continue looprecoveredValue6;
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprdvq recoveredValue105 = new com.spire.presentation.packages.sprdvq();
               com.spire.presentation.packages.sprdvq recoveredValue106 = recoveredValue105;
               ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue106)).spr_u232B_ = recoveredValue4;
               com.spire.presentation.packages.sprler recoveredValue107 = com.spire.presentation.packages.sprler.spr_u2031_;
               ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue106)).spr_u232C_ = recoveredValue107;
               ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue106)).spr_u222E_ = 1.0F;
               ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue106)).spr_u2013_ = 0.0F;
               ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue106)).spr_u2042_ = 0.0F;
               com.spire.presentation.packages.sprvfr recoveredValue108 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue106)).spr_u2019_;
               com.spire.presentation.packages.sprfdr recoveredValue110 = new com.spire.presentation.packages.sprfdr();
               int recoveredValue111 = ((com.spire.presentation.packages.sprvfr)(recoveredValue108)).spr_u2159__u2539_((com.spire.presentation.packages.sprfdr)(recoveredValue110));
               com.spire.presentation.packages.sprvfr recoveredValue112 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue106)).spr_u2019_;
               com.spire.presentation.packages.sprfdr recoveredValue113 = ((com.spire.presentation.packages.sprvfr)(recoveredValue112)).spr_u2534_((int)(0));
               ((com.spire.presentation.packages.sprfdr)(recoveredValue113)).spr_u2020_ = 0.0F;
               com.spire.presentation.packages.sprvfr recoveredValue114 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue106)).spr_u2019_;
               com.spire.presentation.packages.sprfdr recoveredValue115 = ((com.spire.presentation.packages.sprvfr)(recoveredValue114)).spr_u2534_((int)(0));
               com.spire.presentation.packages.sprcyq recoveredValue116 = ((com.spire.presentation.packages.sprfdr)(recoveredValue115)).spr_u201D_;
               com.spire.presentation.packages.sprbfr recoveredValue117 = com.spire.presentation.packages.sprbfr.spr_u2026_;
               ((com.spire.presentation.packages.sprcyq)(recoveredValue116)).spr_u2019_ = recoveredValue117;
               long recoveredValue118 = (recoveredValue2 - 1L);
               int recoveredValue119 = (recoveredValue4 > recoveredValue118 ? 1 : recoveredValue4 == recoveredValue118 ? 0 : -1);
               if (recoveredValue119 != 0) {
                  int recoveredValue120 = (recoveredValue4 > recoveredValue2 ? 1 : recoveredValue4 == recoveredValue2 ? 0 : -1);
                  if (recoveredValue120 != 0) {
                     com.spire.presentation.drawing.timeline.TimeNodes recoveredValue121 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue3)).getChildNodes();
                     int recoveredValue122 = ((com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue121)).spr_u2538__u253A_((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue106));
                     com.spire.presentation.packages.sprdvq recoveredValue123 = recoveredValue106;
                     long recoveredValue124 = (recoveredValue4 + 1L);
                     long recoveredValue125 = recoveredValue124;
                     com.spire.presentation.drawing.timeline.TimeNode recoveredValue126 = (com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue123);
                     long recoveredValue127 = (long)(recoveredValue125);
                     long recoveredValue128 = (long)(recoveredValue125);
                     recoveredValue3 = recoveredValue126;
                     recoveredValue4 = recoveredValue127;
                     recoveredValue5 = recoveredValue128;
                     continue looprecoveredValue6;
                  } else {
                     com.spire.presentation.packages.sprdvq recoveredValue129 = (com.spire.presentation.packages.sprdvq)((java.lang.Object)(recoveredValue106));
                     java.lang.String recoveredValue130 = "playFrom(0.0)";
                     ((com.spire.presentation.packages.sprdvq)(recoveredValue129)).spr_u2031_ = recoveredValue130;
                     com.spire.presentation.packages.sprowq recoveredValue131 = com.spire.presentation.packages.sprowq.spr_u2018_;
                     ((com.spire.presentation.packages.sprdvq)(recoveredValue129)).spr_u201D_ = recoveredValue131;
                     com.spire.presentation.packages.sprcyq recoveredValue132 = ((com.spire.presentation.packages.spragr)(recoveredValue129)).spr_u2026_;
                     com.spire.presentation.packages.sprbfr recoveredValue133 = com.spire.presentation.packages.sprbfr.spr_u00B6_;
                     ((com.spire.presentation.packages.sprcyq)(recoveredValue132)).spr_u2019_ = recoveredValue133;
                     com.spire.presentation.packages.sprcyq recoveredValue134 = ((com.spire.presentation.packages.spragr)(recoveredValue129)).spr_u2026_;
                     long recoveredValue135 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2120__u253E_();
                     java.lang.String recoveredValue136 = java.lang.String.valueOf((long)(recoveredValue135));
                     ((com.spire.presentation.packages.sprcyq)(recoveredValue134)).spr_u2013_ = recoveredValue136;
                     com.spire.presentation.drawing.timeline.TimeNodes recoveredValue137 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue3)).getChildNodes();
                     int recoveredValue138 = ((com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue137)).spr_u2538__u253A_((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue106));
                     com.spire.presentation.packages.sprdvq recoveredValue139 = recoveredValue106;
                     long recoveredValue140 = (recoveredValue4 + 1L);
                     long recoveredValue141 = recoveredValue140;
                     com.spire.presentation.drawing.timeline.TimeNode recoveredValue142 = (com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue139);
                     long recoveredValue143 = (long)(recoveredValue141);
                     long recoveredValue144 = (long)(recoveredValue141);
                     recoveredValue3 = recoveredValue142;
                     recoveredValue4 = recoveredValue143;
                     recoveredValue5 = recoveredValue144;
                     continue looprecoveredValue6;
                  }
               } else {
                  ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue106)).spr_u2026_ = 2147483649L;
                  ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue106)).spr_u00A7_ = 2147483649L;
                  com.spire.presentation.packages.sproxq recoveredValue145 = com.spire.presentation.packages.sproxq.spr_u2026_;
                  ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue106)).spr_u2327_ = recoveredValue145;
                  boolean recoveredValue146 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2026_;
                  if ((recoveredValue146 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprtfr recoveredValue147 = com.spire.presentation.packages.sprtfr.spr_u2031_;
                     ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue106)).spr_uFE3B_ = recoveredValue147;
                     int recoveredValue148 = (recoveredValue4 > recoveredValue2 ? 1 : recoveredValue4 == recoveredValue2 ? 0 : -1);
                     if (recoveredValue148 != 0) {
                        com.spire.presentation.drawing.timeline.TimeNodes recoveredValue149 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue3)).getChildNodes();
                        int recoveredValue150 = ((com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue149)).spr_u2538__u253A_((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue106));
                        com.spire.presentation.packages.sprdvq recoveredValue151 = recoveredValue106;
                        long recoveredValue152 = (recoveredValue4 + 1L);
                        long recoveredValue153 = recoveredValue152;
                        com.spire.presentation.drawing.timeline.TimeNode recoveredValue154 = (com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue151);
                        long recoveredValue155 = (long)(recoveredValue153);
                        long recoveredValue156 = (long)(recoveredValue153);
                        recoveredValue3 = recoveredValue154;
                        recoveredValue4 = recoveredValue155;
                        recoveredValue5 = recoveredValue156;
                        continue looprecoveredValue6;
                     } else {
                        com.spire.presentation.packages.sprdvq recoveredValue157 = (com.spire.presentation.packages.sprdvq)((java.lang.Object)(recoveredValue106));
                        java.lang.String recoveredValue158 = "playFrom(0.0)";
                        ((com.spire.presentation.packages.sprdvq)(recoveredValue157)).spr_u2031_ = recoveredValue158;
                        com.spire.presentation.packages.sprowq recoveredValue159 = com.spire.presentation.packages.sprowq.spr_u2018_;
                        ((com.spire.presentation.packages.sprdvq)(recoveredValue157)).spr_u201D_ = recoveredValue159;
                        com.spire.presentation.packages.sprcyq recoveredValue160 = ((com.spire.presentation.packages.spragr)(recoveredValue157)).spr_u2026_;
                        com.spire.presentation.packages.sprbfr recoveredValue161 = com.spire.presentation.packages.sprbfr.spr_u00B6_;
                        ((com.spire.presentation.packages.sprcyq)(recoveredValue160)).spr_u2019_ = recoveredValue161;
                        com.spire.presentation.packages.sprcyq recoveredValue162 = ((com.spire.presentation.packages.spragr)(recoveredValue157)).spr_u2026_;
                        long recoveredValue163 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2120__u253E_();
                        java.lang.String recoveredValue164 = java.lang.String.valueOf((long)(recoveredValue163));
                        ((com.spire.presentation.packages.sprcyq)(recoveredValue162)).spr_u2013_ = recoveredValue164;
                        com.spire.presentation.drawing.timeline.TimeNodes recoveredValue165 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue3)).getChildNodes();
                        int recoveredValue166 = ((com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue165)).spr_u2538__u253A_((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue106));
                        com.spire.presentation.packages.sprdvq recoveredValue167 = recoveredValue106;
                        long recoveredValue168 = (recoveredValue4 + 1L);
                        long recoveredValue169 = recoveredValue168;
                        com.spire.presentation.drawing.timeline.TimeNode recoveredValue170 = (com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue167);
                        long recoveredValue171 = (long)(recoveredValue169);
                        long recoveredValue172 = (long)(recoveredValue169);
                        recoveredValue3 = recoveredValue170;
                        recoveredValue4 = recoveredValue171;
                        recoveredValue5 = recoveredValue172;
                        continue looprecoveredValue6;
                     }
                  } else {
                     com.spire.presentation.packages.sprtfr recoveredValue173 = com.spire.presentation.packages.sprtfr.spr_u00AE_;
                     ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue106)).spr_uFE3B_ = recoveredValue173;
                     int recoveredValue174 = (recoveredValue4 > recoveredValue2 ? 1 : recoveredValue4 == recoveredValue2 ? 0 : -1);
                     if (recoveredValue174 != 0) {
                        com.spire.presentation.drawing.timeline.TimeNodes recoveredValue175 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue3)).getChildNodes();
                        int recoveredValue176 = ((com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue175)).spr_u2538__u253A_((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue106));
                        com.spire.presentation.packages.sprdvq recoveredValue177 = recoveredValue106;
                        long recoveredValue178 = (recoveredValue4 + 1L);
                        long recoveredValue179 = recoveredValue178;
                        com.spire.presentation.drawing.timeline.TimeNode recoveredValue180 = (com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue177);
                        long recoveredValue181 = (long)(recoveredValue179);
                        long recoveredValue182 = (long)(recoveredValue179);
                        recoveredValue3 = recoveredValue180;
                        recoveredValue4 = recoveredValue181;
                        recoveredValue5 = recoveredValue182;
                        continue looprecoveredValue6;
                     } else {
                        com.spire.presentation.packages.sprdvq recoveredValue183 = (com.spire.presentation.packages.sprdvq)((java.lang.Object)(recoveredValue106));
                        java.lang.String recoveredValue184 = "playFrom(0.0)";
                        ((com.spire.presentation.packages.sprdvq)(recoveredValue183)).spr_u2031_ = recoveredValue184;
                        com.spire.presentation.packages.sprowq recoveredValue185 = com.spire.presentation.packages.sprowq.spr_u2018_;
                        ((com.spire.presentation.packages.sprdvq)(recoveredValue183)).spr_u201D_ = recoveredValue185;
                        com.spire.presentation.packages.sprcyq recoveredValue186 = ((com.spire.presentation.packages.spragr)(recoveredValue183)).spr_u2026_;
                        com.spire.presentation.packages.sprbfr recoveredValue187 = com.spire.presentation.packages.sprbfr.spr_u00B6_;
                        ((com.spire.presentation.packages.sprcyq)(recoveredValue186)).spr_u2019_ = recoveredValue187;
                        com.spire.presentation.packages.sprcyq recoveredValue188 = ((com.spire.presentation.packages.spragr)(recoveredValue183)).spr_u2026_;
                        long recoveredValue189 = ((com.spire.presentation.packages.sprhjca)(this)).spr_u2120__u253E_();
                        java.lang.String recoveredValue190 = java.lang.String.valueOf((long)(recoveredValue189));
                        ((com.spire.presentation.packages.sprcyq)(recoveredValue188)).spr_u2013_ = recoveredValue190;
                        com.spire.presentation.drawing.timeline.TimeNodes recoveredValue191 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue3)).getChildNodes();
                        int recoveredValue192 = ((com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue191)).spr_u2538__u253A_((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue106));
                        com.spire.presentation.packages.sprdvq recoveredValue193 = recoveredValue106;
                        long recoveredValue194 = (recoveredValue4 + 1L);
                        long recoveredValue195 = recoveredValue194;
                        com.spire.presentation.drawing.timeline.TimeNode recoveredValue196 = (com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue193);
                        long recoveredValue197 = (long)(recoveredValue195);
                        long recoveredValue198 = (long)(recoveredValue195);
                        recoveredValue3 = recoveredValue196;
                        recoveredValue4 = recoveredValue197;
                        recoveredValue5 = recoveredValue198;
                        continue looprecoveredValue6;
                     }
                  }
               }
            }
         }
      }
   }
}
