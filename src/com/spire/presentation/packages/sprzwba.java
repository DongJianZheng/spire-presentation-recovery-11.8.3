package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.AppException;
import com.spire.presentation.AudioVolumeType;
import com.spire.presentation.ClickHyperlink;
import com.spire.presentation.DocumentEditException;
import com.spire.presentation.IVideo;
import com.spire.presentation.ShapeCollection;
import com.spire.presentation.SlidePicture;
import com.spire.presentation.TriState;
import com.spire.presentation.VideoData;
import com.spire.presentation.VideoPlayMode;
import com.spire.presentation.collections.AnimationEffectCollection;
import com.spire.presentation.drawing.IImageData;
import com.spire.presentation.drawing.animation.AnimationEffect;
import com.spire.presentation.drawing.animation.AnimationEffectSubtype;
import com.spire.presentation.drawing.animation.AnimationEffectType;
import com.spire.presentation.drawing.animation.AnimationTriggerType;
import com.spire.presentation.drawing.timeline.TimeNode;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprzwba extends SlidePicture implements IVideo {
   public float[] spr_u2046_;
   public String spr_u2122_ = "";
   public String spr_u2021_ = "";
   public AudioVolumeType spr_u2022_;
   public boolean spr_u00AE_;
   private static final String spr_u00A9_ = "{DAA4B4D4-6D71-4841-9C94-3DE7FCFB9230}";
   public static final String spr_u2019_ = "http://schemas.microsoft.com/office/2007/relationships/media";
   public static final String spr_u00B6_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/image";
   public VideoPlayMode spr_u201C_;
   public static final String spr_u2018_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/video";
   public boolean spr_u2020_;
   public boolean spr_u2026_;
   public VideoData spr_u201D_ = null;
   public boolean spr_u2031_;

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u232C__u2540_(com.spire.presentation.packages.sprdpz arg0) throws java.lang.Exception {
      com.spire.presentation.packages.sprhfr recoveredValue0 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
      joinrecoveredValue1: {
if (recoveredValue0 != null) {
         
         break joinrecoveredValue1;
      } else {
         java.lang.Object recoveredValue10;
         tryExitrecoveredValue3: {
   try {
            com.spire.presentation.ActiveSlide recoveredValue4 = ((com.spire.presentation.packages.sprzwba)(this)).getParent();
            com.spire.presentation.packages.sprnxy recoveredValue5 = ((com.spire.presentation.ActiveSlide)(recoveredValue4)).spr_u203B__u2591_();
            com.spire.presentation.packages.sprnxy recoveredValue6 = recoveredValue5;
            recoveredValue10 = (java.lang.Object)(recoveredValue6);
            break tryExitrecoveredValue3;
         } catch (java.lang.Exception recoveredValue8) {
            ((java.lang.Exception)(recoveredValue8)).printStackTrace();
            recoveredValue10 = (java.lang.Object)(recoveredValue8);
            break tryExitrecoveredValue3;
         }
         }
         java.lang.Object recoveredValue25;
         tryExitrecoveredValue11: {
   try {
            com.spire.presentation.ShapeCollection recoveredValue12 = ((com.spire.presentation.Shape)(this)).spr_u00AC_;
            com.spire.presentation.GroupShape recoveredValue13 = ((com.spire.presentation.collections.ShapeList)(recoveredValue12)).spr_u2023_;
            com.spire.presentation.packages.sprhfr recoveredValue14 = ((com.spire.presentation.Shape)(recoveredValue13)).spr_uFE3B_;
            java.lang.String recoveredValue15 = "pic";
            java.lang.String recoveredValue16 = "http://schemas.openxmlformats.org/presentationml/2006/main";
            com.spire.presentation.packages.sprhfr recoveredValue17 = ((com.spire.presentation.packages.sprhfr)(recoveredValue14)).spr_u25A1__u253B_((java.lang.String)(recoveredValue15), (java.lang.String)(recoveredValue16));
            ((com.spire.presentation.Shape)(this)).spr_uFE3B_ = recoveredValue17;
            recoveredValue25 = (java.lang.Object)(recoveredValue10);
            break tryExitrecoveredValue11;
         } catch (java.lang.IllegalAccessException recoveredValue19) {
            ((java.lang.IllegalAccessException)(recoveredValue19)).printStackTrace();
            recoveredValue25 = (java.lang.Object)(recoveredValue19);
            break tryExitrecoveredValue11;
         } catch (java.lang.reflect.InvocationTargetException recoveredValue21) {
            ((java.lang.reflect.InvocationTargetException)(recoveredValue21)).printStackTrace();
            recoveredValue25 = (java.lang.Object)(recoveredValue21);
            break tryExitrecoveredValue11;
         } catch (java.lang.InstantiationException recoveredValue23) {
            ((java.lang.InstantiationException)(recoveredValue23)).printStackTrace();
            recoveredValue25 = (java.lang.Object)(recoveredValue23);
            break tryExitrecoveredValue11;
         }
         }
         tryExitrecoveredValue26: {
   try {
            java.lang.String recoveredValue27 = "nvPicPr";
            java.lang.String recoveredValue28 = "spPr";
            ((com.spire.presentation.packages.sprzwba)(this)).spr_u2587__u253F_((java.lang.String)(recoveredValue27), (java.lang.String)(recoveredValue28));
            
            break tryExitrecoveredValue26;
         } catch (java.lang.IllegalAccessException recoveredValue30) {
            ((java.lang.IllegalAccessException)(recoveredValue30)).printStackTrace();
            
            break tryExitrecoveredValue26;
         } catch (java.lang.InstantiationException recoveredValue32) {
            ((java.lang.InstantiationException)(recoveredValue32)).printStackTrace();
            
            break tryExitrecoveredValue26;
         } catch (java.lang.reflect.InvocationTargetException recoveredValue34) {
            ((java.lang.reflect.InvocationTargetException)(recoveredValue34)).printStackTrace();
            
            break tryExitrecoveredValue26;
         }
         }
         
         break joinrecoveredValue1;
      }
      }
      tryExitrecoveredValue37: {
try {
         com.spire.presentation.packages.sprhfr recoveredValue38 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
         com.spire.presentation.packages.sprowy recoveredValue39 = (com.spire.presentation.packages.sprowy)((java.lang.Object)(recoveredValue38));
         com.spire.presentation.packages.sprkyy recoveredValue40 = ((com.spire.presentation.packages.sprowy)(recoveredValue39)).spr_u2155__u2591_();
         com.spire.presentation.packages.sprbgz recoveredValue41 = ((com.spire.presentation.packages.sprkyy)(recoveredValue40)).spr_u25A5__u2590_();
         java.lang.String recoveredValue42 = "videoFile";
         java.lang.String recoveredValue43 = "http://schemas.openxmlformats.org/drawingml/2006/main";
         com.spire.presentation.packages.sprhfr recoveredValue44 = ((com.spire.presentation.packages.sprbgz)(recoveredValue41)).spr_u232D__u253B_((java.lang.String)(recoveredValue42), (java.lang.String)(recoveredValue43));
         
         break tryExitrecoveredValue37;
      } catch (java.lang.IllegalAccessException recoveredValue46) {
         ((java.lang.IllegalAccessException)(recoveredValue46)).printStackTrace();
         
         break tryExitrecoveredValue37;
      } catch (java.lang.reflect.InvocationTargetException recoveredValue48) {
         ((java.lang.reflect.InvocationTargetException)(recoveredValue48)).printStackTrace();
         
         break tryExitrecoveredValue37;
      } catch (java.lang.InstantiationException recoveredValue50) {
         ((java.lang.InstantiationException)(recoveredValue50)).printStackTrace();
         
         break tryExitrecoveredValue37;
      }
      }
      com.spire.presentation.TriState recoveredValue52 = com.spire.presentation.TriState.TRUE;
      com.spire.presentation.TriState recoveredValue53 = recoveredValue52;
      com.spire.presentation.ActiveSlide recoveredValue54 = ((com.spire.presentation.packages.sprzwba)(this)).getParent();
      com.spire.presentation.packages.sprnxy recoveredValue55 = ((com.spire.presentation.ActiveSlide)(recoveredValue54)).spr_u203B__u2591_();
      com.spire.presentation.packages.sprpcz recoveredValue56 = ((com.spire.presentation.packages.sprnxy)(recoveredValue55)).spr_u322F__u20E0__u253B_();
      com.spire.presentation.packages.spragp recoveredValue57 = ((com.spire.presentation.packages.sprpcz)(recoveredValue56)).spr_u2018_;
      java.util.Iterator recoveredValue58 = ((java.lang.Iterable)(recoveredValue57)).iterator();
      java.util.Iterator recoveredValue59 = recoveredValue58;
      com.spire.presentation.TriState recoveredValue60 = (com.spire.presentation.TriState)(recoveredValue53);
      looprecoveredValue61: while (true) {
         boolean recoveredValue62 = ((java.util.Iterator)(recoveredValue59)).hasNext();
         if ((recoveredValue62 ? 1 : 0) == 0) {
            java.lang.Object recoveredValue63 = null;
            java.lang.Object recoveredValue64 = null;
            int recoveredValue65 = 1;
            com.spire.presentation.packages.sprhfr recoveredValue66 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
            com.spire.presentation.packages.sprowy recoveredValue67 = (com.spire.presentation.packages.sprowy)((java.lang.Object)(recoveredValue66));
            com.spire.presentation.packages.sprkyy recoveredValue68 = ((com.spire.presentation.packages.sprowy)(recoveredValue67)).spr_u2155__u2591_();
            com.spire.presentation.packages.sprbgz recoveredValue69 = ((com.spire.presentation.packages.sprkyy)(recoveredValue68)).spr_u25A5__u2590_();
            java.lang.String recoveredValue70 = "videoFile";
            java.lang.String recoveredValue71 = "http://schemas.openxmlformats.org/drawingml/2006/main";
            com.spire.presentation.packages.sprhfr recoveredValue72 = ((com.spire.presentation.packages.sprbgz)(recoveredValue69)).spr_u2120__u253A_((java.lang.String)(recoveredValue70), (java.lang.String)(recoveredValue71));
            com.spire.presentation.packages.sprhfr recoveredValue73 = recoveredValue72;
            com.spire.presentation.VideoData recoveredValue74 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u201D_;
            com.spire.presentation.packages.spredz recoveredValue195;
            com.spire.presentation.packages.spredz recoveredValue196;
            int recoveredValue197;
            com.spire.presentation.packages.sprhfr recoveredValue198;
            joinrecoveredValue75: {
      if (recoveredValue74 == null) {
               com.spire.presentation.packages.spredz recoveredValue76 = (com.spire.presentation.packages.spredz)((com.spire.presentation.packages.spredz)(recoveredValue63));
               java.lang.Object recoveredValue77 = (java.lang.Object)((java.lang.Object)(recoveredValue64));
               com.spire.presentation.packages.spredz recoveredValue100;
               com.spire.presentation.packages.spredz recoveredValue101;
               tryExitrecoveredValue78: {
         try {
                  com.spire.presentation.ActiveSlide recoveredValue79 = ((com.spire.presentation.packages.sprzwba)(this)).getParent();
                  com.spire.presentation.packages.sprnxy recoveredValue80 = ((com.spire.presentation.ActiveSlide)(recoveredValue79)).spr_u203B__u2591_();
                  com.spire.presentation.packages.sprpcz recoveredValue81 = ((com.spire.presentation.packages.sprnxy)(recoveredValue80)).spr_u322F__u20E0__u253B_();
                  java.lang.String recoveredValue82 = "http://schemas.microsoft.com/office/2007/relationships/media";
                  java.lang.String recoveredValue83 = ((com.spire.presentation.packages.sprzwba)(this)).getLinkPathLong();
                  java.lang.String recoveredValue84 = com.spire.presentation.packages.spraqaa.spr_u2511__u25A5_((java.lang.String)(recoveredValue83));
                  com.spire.presentation.packages.spredz recoveredValue85 = ((com.spire.presentation.packages.sprpcz)(recoveredValue81)).spr_u2109__u258F_((java.lang.String)(recoveredValue82), (java.lang.String)(recoveredValue84), (com.spire.presentation.TriState)(recoveredValue60));
                  com.spire.presentation.packages.spredz recoveredValue86 = recoveredValue85;
                  recoveredValue76 = (com.spire.presentation.packages.spredz)(recoveredValue86);
                  com.spire.presentation.ActiveSlide recoveredValue87 = ((com.spire.presentation.packages.sprzwba)(this)).getParent();
                  com.spire.presentation.packages.sprnxy recoveredValue88 = ((com.spire.presentation.ActiveSlide)(recoveredValue87)).spr_u203B__u2591_();
                  com.spire.presentation.packages.sprpcz recoveredValue89 = ((com.spire.presentation.packages.sprnxy)(recoveredValue88)).spr_u322F__u20E0__u253B_();
                  java.lang.String recoveredValue90 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/video";
                  java.lang.String recoveredValue91 = ((com.spire.presentation.packages.sprzwba)(this)).getLinkPathLong();
                  java.lang.String recoveredValue92 = com.spire.presentation.packages.spraqaa.spr_u2511__u25A5_((java.lang.String)(recoveredValue91));
                  com.spire.presentation.packages.spredz recoveredValue93 = ((com.spire.presentation.packages.sprpcz)(recoveredValue89)).spr_u2109__u258F_((java.lang.String)(recoveredValue90), (java.lang.String)(recoveredValue92), (com.spire.presentation.TriState)(recoveredValue60));
                  com.spire.presentation.packages.spredz recoveredValue94 = recoveredValue93;
                  recoveredValue77 = (java.lang.Object)(recoveredValue94);
                  recoveredValue100 = (com.spire.presentation.packages.spredz)(recoveredValue86);
         recoveredValue101 = (com.spire.presentation.packages.spredz)(recoveredValue94);
                  break tryExitrecoveredValue78;
               } catch (java.lang.Exception recoveredValue96) {
                  com.spire.presentation.packages.spredz recoveredValue97 = recoveredValue76;
                  java.lang.Object recoveredValue98 = recoveredValue77;
                  ((java.lang.Exception)(recoveredValue96)).printStackTrace();
                  recoveredValue100 = (com.spire.presentation.packages.spredz)(recoveredValue97);
         recoveredValue101 = (com.spire.presentation.packages.spredz)((com.spire.presentation.packages.spredz)(recoveredValue98));
                  break tryExitrecoveredValue78;
               }
               }
               com.spire.presentation.drawing.ExtensionList recoveredValue102 = ((com.spire.presentation.Shape)(this)).spr_u2243_;
               java.lang.String recoveredValue103 = "{DAA4B4D4-6D71-4841-9C94-3DE7FCFB9230}";
               com.spire.presentation.packages.sprhfr recoveredValue104 = ((com.spire.presentation.drawing.ExtensionList)(recoveredValue102)).spr_u253C__u253A_((java.lang.String)(recoveredValue103));
               com.spire.presentation.packages.sprhfr recoveredValue105 = recoveredValue104;
               if (recoveredValue104 == null) {
                  recoveredValue195 = (com.spire.presentation.packages.spredz)(recoveredValue100);
      recoveredValue196 = (com.spire.presentation.packages.spredz)(recoveredValue101);
      recoveredValue197 = (int)(recoveredValue65);
      recoveredValue198 = (com.spire.presentation.packages.sprhfr)(recoveredValue105);
                  break joinrecoveredValue75;
               } else {
                  java.lang.String recoveredValue107 = "media";
                  java.lang.String recoveredValue108 = "http://schemas.microsoft.com/office/powerpoint/2010/main";
                  com.spire.presentation.packages.sprhfr recoveredValue109 = ((com.spire.presentation.packages.sprhfr)(recoveredValue105)).spr_u2120__u253A_((java.lang.String)(recoveredValue107), (java.lang.String)(recoveredValue108));
                  com.spire.presentation.packages.sprhfr recoveredValue110 = recoveredValue109;
                  if (recoveredValue109 == null) {
                     recoveredValue195 = (com.spire.presentation.packages.spredz)(recoveredValue100);
      recoveredValue196 = (com.spire.presentation.packages.spredz)(recoveredValue101);
      recoveredValue197 = (int)(recoveredValue65);
      recoveredValue198 = (com.spire.presentation.packages.sprhfr)(recoveredValue105);
                     break joinrecoveredValue75;
                  } else {
                     java.lang.String recoveredValue112 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u2122_;
                     if (recoveredValue112 == null) {
                        java.lang.String recoveredValue113 = "link";
                        java.lang.String recoveredValue114 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue110)).spr_u2510__u253B_((java.lang.String)(recoveredValue113), (java.lang.String)(recoveredValue114));
                        recoveredValue195 = (com.spire.presentation.packages.spredz)(recoveredValue100);
      recoveredValue196 = (com.spire.presentation.packages.spredz)(recoveredValue101);
      recoveredValue197 = (int)(recoveredValue65);
      recoveredValue198 = (com.spire.presentation.packages.sprhfr)(recoveredValue105);
                        break joinrecoveredValue75;
                     } else {
                        java.lang.String recoveredValue116 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u2122_;
                        int recoveredValue117 = ((java.lang.String)(recoveredValue116)).length();
                        if (recoveredValue117 > 0) {
                           recoveredValue195 = (com.spire.presentation.packages.spredz)(recoveredValue100);
      recoveredValue196 = (com.spire.presentation.packages.spredz)(recoveredValue101);
      recoveredValue197 = (int)(recoveredValue65);
      recoveredValue198 = (com.spire.presentation.packages.sprhfr)(recoveredValue105);
                           break joinrecoveredValue75;
                        } else {
                           java.lang.String recoveredValue119 = "link";
                           java.lang.String recoveredValue120 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
                           ((com.spire.presentation.packages.sprhfr)(recoveredValue110)).spr_u2510__u253B_((java.lang.String)(recoveredValue119), (java.lang.String)(recoveredValue120));
                           recoveredValue195 = (com.spire.presentation.packages.spredz)(recoveredValue100);
      recoveredValue196 = (com.spire.presentation.packages.spredz)(recoveredValue101);
      recoveredValue197 = (int)(recoveredValue65);
      recoveredValue198 = (com.spire.presentation.packages.sprhfr)(recoveredValue105);
                           break joinrecoveredValue75;
                        }
                     }
                  }
               }
            } else {
               java.lang.Object recoveredValue122 = (java.lang.Object)((java.lang.Object)(recoveredValue63));
               com.spire.presentation.packages.spredz recoveredValue137;
               tryExitrecoveredValue123: {
         try {
                  com.spire.presentation.ActiveSlide recoveredValue124 = ((com.spire.presentation.packages.sprzwba)(this)).getParent();
                  com.spire.presentation.packages.sprnxy recoveredValue125 = ((com.spire.presentation.ActiveSlide)(recoveredValue124)).spr_u203B__u2591_();
                  com.spire.presentation.packages.sprpcz recoveredValue126 = ((com.spire.presentation.packages.sprnxy)(recoveredValue125)).spr_u322F__u20E0__u253B_();
                  java.lang.String recoveredValue127 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/video";
                  com.spire.presentation.VideoData recoveredValue128 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u201D_;
                  java.lang.String recoveredValue129 = ((com.spire.presentation.VideoData)(recoveredValue128)).getPartName();
                  com.spire.presentation.TriState recoveredValue130 = com.spire.presentation.TriState.FALSE;
                  com.spire.presentation.packages.spredz recoveredValue131 = ((com.spire.presentation.packages.sprpcz)(recoveredValue126)).spr_u2109__u258F_((java.lang.String)(recoveredValue127), (java.lang.String)(recoveredValue129), (com.spire.presentation.TriState)(recoveredValue130));
                  com.spire.presentation.packages.spredz recoveredValue132 = recoveredValue131;
                  recoveredValue122 = (java.lang.Object)(recoveredValue132);
                  recoveredValue137 = (com.spire.presentation.packages.spredz)(recoveredValue132);
                  break tryExitrecoveredValue123;
               } catch (java.lang.Exception recoveredValue134) {
                  java.lang.Object recoveredValue135 = recoveredValue122;
                  ((java.lang.Exception)(recoveredValue134)).printStackTrace();
                  recoveredValue137 = (com.spire.presentation.packages.spredz)((com.spire.presentation.packages.spredz)(recoveredValue135));
                  break tryExitrecoveredValue123;
               }
               }
               java.lang.Object recoveredValue138 = null;
               java.lang.Object recoveredValue139 = (java.lang.Object)((java.lang.Object)(recoveredValue138));
               com.spire.presentation.packages.sprhfr recoveredValue155;
               tryExitrecoveredValue140: {
         try {
                  com.spire.presentation.drawing.ExtensionList recoveredValue141 = ((com.spire.presentation.Shape)(this)).spr_u2243_;
                  java.lang.String recoveredValue142 = "{DAA4B4D4-6D71-4841-9C94-3DE7FCFB9230}";
                  com.spire.presentation.packages.sprhfr recoveredValue143 = ((com.spire.presentation.drawing.ExtensionList)(recoveredValue141)).spr_u2440__u2539_((java.lang.String)(recoveredValue142));
                  com.spire.presentation.packages.sprhfr recoveredValue144 = recoveredValue143;
                  recoveredValue139 = (java.lang.Object)(recoveredValue144);
                  recoveredValue155 = (com.spire.presentation.packages.sprhfr)(recoveredValue144);
                  break tryExitrecoveredValue140;
               } catch (java.lang.IllegalAccessException recoveredValue146) {
                  java.lang.Object recoveredValue147 = recoveredValue139;
                  ((java.lang.IllegalAccessException)(recoveredValue146)).printStackTrace();
                  recoveredValue155 = (com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue147));
                  break tryExitrecoveredValue140;
               } catch (java.lang.reflect.InvocationTargetException recoveredValue149) {
                  java.lang.Object recoveredValue150 = recoveredValue139;
                  ((java.lang.reflect.InvocationTargetException)(recoveredValue149)).printStackTrace();
                  recoveredValue155 = (com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue150));
                  break tryExitrecoveredValue140;
               } catch (java.lang.InstantiationException recoveredValue152) {
                  java.lang.Object recoveredValue153 = recoveredValue139;
                  ((java.lang.InstantiationException)(recoveredValue152)).printStackTrace();
                  recoveredValue155 = (com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue153));
                  break tryExitrecoveredValue140;
               }
               }
               java.lang.Object recoveredValue156 = null;
               java.lang.Object recoveredValue157 = (java.lang.Object)((java.lang.Object)(recoveredValue156));
               com.spire.presentation.packages.sprhfr recoveredValue173;
               com.spire.presentation.packages.sprhfr recoveredValue174;
               tryExitrecoveredValue158: {
         try {
                  java.lang.String recoveredValue159 = "media";
                  java.lang.String recoveredValue160 = "http://schemas.microsoft.com/office/powerpoint/2010/main";
                  com.spire.presentation.packages.sprhfr recoveredValue161 = ((com.spire.presentation.packages.sprhfr)(recoveredValue155)).spr_u232D__u253B_((java.lang.String)(recoveredValue159), (java.lang.String)(recoveredValue160));
                  com.spire.presentation.packages.sprhfr recoveredValue162 = recoveredValue161;
                  recoveredValue157 = (java.lang.Object)(recoveredValue162);
                  recoveredValue173 = (com.spire.presentation.packages.sprhfr)(recoveredValue162);
         recoveredValue174 = (com.spire.presentation.packages.sprhfr)(recoveredValue162);
                  break tryExitrecoveredValue158;
               } catch (java.lang.IllegalAccessException recoveredValue164) {
                  java.lang.Object recoveredValue165 = recoveredValue157;
                  ((java.lang.IllegalAccessException)(recoveredValue164)).printStackTrace();
                  recoveredValue173 = (com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue165));
         recoveredValue174 = (com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue165));
                  break tryExitrecoveredValue158;
               } catch (java.lang.reflect.InvocationTargetException recoveredValue167) {
                  java.lang.Object recoveredValue168 = recoveredValue157;
                  ((java.lang.reflect.InvocationTargetException)(recoveredValue167)).printStackTrace();
                  recoveredValue173 = (com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue168));
         recoveredValue174 = (com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue168));
                  break tryExitrecoveredValue158;
               } catch (java.lang.InstantiationException recoveredValue170) {
                  java.lang.Object recoveredValue171 = recoveredValue157;
                  ((java.lang.InstantiationException)(recoveredValue170)).printStackTrace();
                  recoveredValue173 = (com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue171));
         recoveredValue174 = (com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue171));
                  break tryExitrecoveredValue158;
               }
               }
               int recoveredValue175 = (int)(recoveredValue65);
               int recoveredValue193;
               tryExitrecoveredValue176: {
         try {
                  java.lang.String recoveredValue177 = "embed";
                  java.lang.String recoveredValue178 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
                  com.spire.presentation.ActiveSlide recoveredValue179 = ((com.spire.presentation.packages.sprzwba)(this)).getParent();
                  com.spire.presentation.packages.sprnxy recoveredValue180 = ((com.spire.presentation.ActiveSlide)(recoveredValue179)).spr_u203B__u2591_();
                  com.spire.presentation.packages.sprpcz recoveredValue181 = ((com.spire.presentation.packages.sprnxy)(recoveredValue180)).spr_u322F__u20E0__u253B_();
                  java.lang.String recoveredValue182 = "http://schemas.microsoft.com/office/2007/relationships/media";
                  com.spire.presentation.VideoData recoveredValue183 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u201D_;
                  java.lang.String recoveredValue184 = ((com.spire.presentation.VideoData)(recoveredValue183)).getPartName();
                  com.spire.presentation.TriState recoveredValue185 = com.spire.presentation.TriState.FALSE;
                  com.spire.presentation.packages.spredz recoveredValue186 = ((com.spire.presentation.packages.sprpcz)(recoveredValue181)).spr_u2109__u258F_((java.lang.String)(recoveredValue182), (java.lang.String)(recoveredValue184), (com.spire.presentation.TriState)(recoveredValue185));
                  java.lang.String recoveredValue187 = ((com.spire.presentation.packages.spredz)(recoveredValue186)).spr_u2539__u2018_();
                  ((com.spire.presentation.packages.sprhfr)(recoveredValue174)).spr_u250F__u253B_((java.lang.String)(recoveredValue177), (java.lang.String)(recoveredValue178), (java.lang.String)(recoveredValue187));
                  int recoveredValue188 = 0;
                  recoveredValue175 = (int)(recoveredValue188);
                  recoveredValue193 = (int)(recoveredValue188);
                  break tryExitrecoveredValue176;
               } catch (java.lang.Exception recoveredValue190) {
                  int recoveredValue191 = recoveredValue175;
                  ((java.lang.Exception)(recoveredValue190)).printStackTrace();
                  recoveredValue193 = (int)(recoveredValue191);
                  break tryExitrecoveredValue176;
               }
               }
               recoveredValue195 = (com.spire.presentation.packages.spredz)(recoveredValue137);
      recoveredValue196 = (com.spire.presentation.packages.spredz)((com.spire.presentation.packages.spredz)(recoveredValue64));
      recoveredValue197 = (int)(recoveredValue193);
      recoveredValue198 = (com.spire.presentation.packages.sprhfr)(recoveredValue155);
               break joinrecoveredValue75;
            }
            }
            ((com.spire.presentation.packages.spredz)(recoveredValue195)).spr_u2588__u2590_((boolean)(((1 & 1) != 0)));
            joinrecoveredValue199: {
      if (recoveredValue197 == 0) {
               java.lang.String recoveredValue200 = "link";
               java.lang.String recoveredValue201 = com.spire.presentation.packages.sprnxy.spr_u2020_;
               java.lang.String recoveredValue202 = ((com.spire.presentation.packages.spredz)(recoveredValue195)).spr_u2539__u2018_();
               java.lang.String recoveredValue203 = ((com.spire.presentation.packages.sprhfr)(recoveredValue73)).spr_u252E__u253B_((java.lang.String)(recoveredValue200), (java.lang.String)(recoveredValue201), (java.lang.String)(recoveredValue202));
               
               break joinrecoveredValue199;
            } else {
               java.lang.String recoveredValue205 = "link";
               java.lang.String recoveredValue206 = com.spire.presentation.packages.sprnxy.spr_u2020_;
               java.lang.String recoveredValue207 = ((com.spire.presentation.packages.spredz)(recoveredValue196)).spr_u2539__u2018_();
               java.lang.String recoveredValue208 = ((com.spire.presentation.packages.sprhfr)(recoveredValue73)).spr_u252E__u253B_((java.lang.String)(recoveredValue205), (java.lang.String)(recoveredValue206), (java.lang.String)(recoveredValue207));
               
               break joinrecoveredValue199;
            }
            }
            com.spire.presentation.packages.sprpvy recoveredValue210 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u2586__u253F_();
            com.spire.presentation.packages.sprukz recoveredValue211 = ((com.spire.presentation.packages.sprpvy)(recoveredValue210)).spr_u2506__u2591_();
            java.lang.String recoveredValue212 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u2021_;
            ((com.spire.presentation.packages.sprukz)(recoveredValue211)).spr_u201C_ = recoveredValue212;
            com.spire.presentation.ActiveSlide recoveredValue213 = ((com.spire.presentation.packages.sprzwba)(this)).getSlide();
            com.spire.presentation.ActiveSlide recoveredValue214 = recoveredValue213;
            long recoveredValue215 = com.spire.presentation.packages.sprhjca.spr_u258C__u2157_((com.spire.presentation.ActiveSlide)(recoveredValue213));
            long recoveredValue216 = recoveredValue215;
            com.spire.presentation.packages.sprpar recoveredValue218 = new com.spire.presentation.packages.sprpar();
            com.spire.presentation.packages.sprpar recoveredValue219 = recoveredValue218;
            com.spire.presentation.VideoPlayMode recoveredValue220 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u201C_;
            com.spire.presentation.VideoPlayMode recoveredValue221 = com.spire.presentation.VideoPlayMode.PRESENTATION;
            joinrecoveredValue222: {
      if (((java.lang.Object)(recoveredValue220)) != ((java.lang.Object)(recoveredValue221))) {
               
               break joinrecoveredValue222;
            } else {
               ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue219)).spr_u2031_ = 999L;
               
               break joinrecoveredValue222;
            }
            }
            com.spire.presentation.packages.sprbyq recoveredValue225 = ((com.spire.presentation.ActiveSlide)(recoveredValue214)).spr_u2042_;
            com.spire.presentation.drawing.timeline.TimeNodes recoveredValue226 = ((com.spire.presentation.packages.sprbyq)(recoveredValue225)).spr_u253D__u2539_();
            com.spire.presentation.drawing.timeline.TimeNode recoveredValue227 = ((com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue226)).get((int)(0));
            com.spire.presentation.drawing.timeline.TimeNodes recoveredValue228 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue227)).getChildNodes();
            int recoveredValue229 = ((com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue228)).spr_u2538__u253A_((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219));
            long recoveredValue230 = (recoveredValue216 + 1L);
            long recoveredValue231 = recoveredValue230;
            long recoveredValue232 = (recoveredValue230 & 4294967295L);
            ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u232B_ = recoveredValue232;
            ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u222E_ = 1.0F;
            ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u2013_ = 0.0F;
            ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u2042_ = 0.0F;
            ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u2022_ = ((0 & 1) != 0);
            com.spire.presentation.packages.sprcdr recoveredValue233 = com.spire.presentation.packages.sprcdr.spr_u2031_;
            ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u201C_ = recoveredValue233;
            ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u00AC_ = java.lang.Float.intBitsToFloat(2143289344);
            boolean recoveredValue234 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u2031_;
            com.spire.presentation.packages.sprler recoveredValue240;
            joinrecoveredValue235: {
      if ((recoveredValue234 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprler recoveredValue236 = com.spire.presentation.packages.sprler.spr_u2031_;
               recoveredValue240 = (com.spire.presentation.packages.sprler)(recoveredValue236);
               break joinrecoveredValue235;
            } else {
               com.spire.presentation.packages.sprler recoveredValue238 = com.spire.presentation.packages.sprler.spr_u2026_;
               recoveredValue240 = (com.spire.presentation.packages.sprler)(recoveredValue238);
               break joinrecoveredValue235;
            }
            }
            ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u232C_ = recoveredValue240;
            boolean recoveredValue241 = ((com.spire.presentation.packages.sprzwba)(this)).getFullScreenMode();
            ((com.spire.presentation.packages.sprpar)(recoveredValue219)).spr_u2031_ = recoveredValue241;
            com.spire.presentation.AudioVolumeType recoveredValue242 = ((com.spire.presentation.packages.sprzwba)(this)).getVolume();
            com.spire.presentation.AudioVolumeType recoveredValue243 = com.spire.presentation.AudioVolumeType.MUTE;
            joinrecoveredValue244: {
      if (((java.lang.Object)(recoveredValue242)) != ((java.lang.Object)(recoveredValue243))) {
               
               break joinrecoveredValue244;
            } else {
               ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue219)).spr_u2026_ = ((0 & 1) != 0);
               
               break joinrecoveredValue244;
            }
            }
            com.spire.presentation.AudioVolumeType recoveredValue247 = ((com.spire.presentation.packages.sprzwba)(this)).getVolume();
            com.spire.presentation.AudioVolumeType recoveredValue248 = com.spire.presentation.AudioVolumeType.MIXED;
            joinrecoveredValue249: {
      if (((java.lang.Object)(recoveredValue247)) == ((java.lang.Object)(recoveredValue248))) {
               
               break joinrecoveredValue249;
            } else {
               float[] recoveredValue251 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u2046_;
               com.spire.presentation.AudioVolumeType recoveredValue252 = ((com.spire.presentation.packages.sprzwba)(this)).getVolume();
               int recoveredValue253 = ((com.spire.presentation.AudioVolumeType)(recoveredValue252)).getValue();
               float recoveredValue254 = recoveredValue251[recoveredValue253];
               ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue219)).spr_u2018_ = recoveredValue254;
               
               break joinrecoveredValue249;
            }
            }
            com.spire.presentation.TriState recoveredValue256 = com.spire.presentation.TriState.FALSE;
            ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u203C_ = recoveredValue256;
            com.spire.presentation.packages.sprcyq recoveredValue257 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue219)).spr_u2020_;
            com.spire.presentation.packages.sprbfr recoveredValue258 = com.spire.presentation.packages.sprbfr.spr_u00B6_;
            ((com.spire.presentation.packages.sprcyq)(recoveredValue257)).spr_u2019_ = recoveredValue258;
            com.spire.presentation.packages.sprcyq recoveredValue259 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue219)).spr_u2020_;
            long recoveredValue260 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u2120__u253E_();
            java.lang.String recoveredValue261 = java.lang.Long.toString((long)(recoveredValue260));
            ((com.spire.presentation.packages.sprcyq)(recoveredValue259)).spr_u2013_ = recoveredValue261;
            boolean recoveredValue262 = ((com.spire.presentation.packages.sprzwba)(this)).getHideAtShowing();
            int recoveredValue266;
            joinrecoveredValue263: {
      if ((recoveredValue262 ? 1 : 0) != 0) {
               recoveredValue266 = (int)(0);
               break joinrecoveredValue263;
            } else {
               recoveredValue266 = (int)(1);
               break joinrecoveredValue263;
            }
            }
            ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue219)).spr_u201D_ = ((recoveredValue266 & 1) != 0);
            boolean recoveredValue267 = ((com.spire.presentation.packages.sprzwba)(this)).getPlayLoopMode();
            float recoveredValue271;
            joinrecoveredValue268: {
      if ((recoveredValue267 ? 1 : 0) == 0) {
               recoveredValue271 = (float)(1.0F);
               break joinrecoveredValue268;
            } else {
               recoveredValue271 = (float)(java.lang.Float.intBitsToFloat(2139095040));
               break joinrecoveredValue268;
            }
            }
            ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u2046_ = recoveredValue271;
            com.spire.presentation.packages.sprvfr recoveredValue272 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u2019_;
            com.spire.presentation.packages.sprfdr recoveredValue274 = new com.spire.presentation.packages.sprfdr();
            int recoveredValue275 = ((com.spire.presentation.packages.sprvfr)(recoveredValue272)).spr_u2159__u2539_((com.spire.presentation.packages.sprfdr)(recoveredValue274));
            com.spire.presentation.packages.sprvfr recoveredValue276 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u2019_;
            com.spire.presentation.packages.sprfdr recoveredValue277 = ((com.spire.presentation.packages.sprvfr)(recoveredValue276)).spr_u2534_((int)(0));
            ((com.spire.presentation.packages.sprfdr)(recoveredValue277)).spr_u2020_ = java.lang.Float.intBitsToFloat(2139095040);
            com.spire.presentation.packages.sprvfr recoveredValue278 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u2019_;
            com.spire.presentation.packages.sprfdr recoveredValue279 = ((com.spire.presentation.packages.sprvfr)(recoveredValue278)).spr_u2534_((int)(0));
            com.spire.presentation.packages.sprcyq recoveredValue280 = ((com.spire.presentation.packages.sprfdr)(recoveredValue279)).spr_u201D_;
            com.spire.presentation.packages.sprbfr recoveredValue281 = com.spire.presentation.packages.sprbfr.spr_u2026_;
            ((com.spire.presentation.packages.sprcyq)(recoveredValue280)).spr_u2019_ = recoveredValue281;
            com.spire.presentation.VideoPlayMode recoveredValue282 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u201C_;
            com.spire.presentation.VideoPlayMode recoveredValue283 = com.spire.presentation.VideoPlayMode.PRESENTATION;
            joinrecoveredValue284: {
      if (((java.lang.Object)(recoveredValue282)) != ((java.lang.Object)(recoveredValue283))) {
               com.spire.presentation.packages.sprvfr recoveredValue285 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u232D_;
               com.spire.presentation.packages.sprfdr recoveredValue287 = new com.spire.presentation.packages.sprfdr();
               int recoveredValue288 = ((com.spire.presentation.packages.sprvfr)(recoveredValue285)).spr_u2159__u2539_((com.spire.presentation.packages.sprfdr)(recoveredValue287));
               com.spire.presentation.packages.sprvfr recoveredValue289 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u232D_;
               com.spire.presentation.packages.sprfdr recoveredValue290 = ((com.spire.presentation.packages.sprvfr)(recoveredValue289)).spr_u2534_((int)(0));
               ((com.spire.presentation.packages.sprfdr)(recoveredValue290)).spr_u2020_ = 0.0F;
               com.spire.presentation.packages.sprvfr recoveredValue291 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u232D_;
               com.spire.presentation.packages.sprfdr recoveredValue292 = ((com.spire.presentation.packages.sprvfr)(recoveredValue291)).spr_u2534_((int)(0));
               com.spire.presentation.packages.sprcyq recoveredValue293 = ((com.spire.presentation.packages.sprfdr)(recoveredValue292)).spr_u201D_;
               com.spire.presentation.packages.sprbfr recoveredValue294 = com.spire.presentation.packages.sprbfr.spr_u201D_;
               ((com.spire.presentation.packages.sprcyq)(recoveredValue293)).spr_u2019_ = recoveredValue294;
               com.spire.presentation.packages.sprvfr recoveredValue295 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u232D_;
               com.spire.presentation.packages.sprfdr recoveredValue296 = ((com.spire.presentation.packages.sprvfr)(recoveredValue295)).spr_u2534_((int)(0));
               com.spire.presentation.packages.sproer recoveredValue297 = com.spire.presentation.packages.sproer.spr_u203C_;
               ((com.spire.presentation.packages.sprfdr)(recoveredValue296)).spr_u2026_ = recoveredValue297;
               com.spire.presentation.packages.sprvfr recoveredValue298 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u232D_;
               com.spire.presentation.packages.sprfdr recoveredValue300 = new com.spire.presentation.packages.sprfdr();
               int recoveredValue301 = ((com.spire.presentation.packages.sprvfr)(recoveredValue298)).spr_u2159__u2539_((com.spire.presentation.packages.sprfdr)(recoveredValue300));
               com.spire.presentation.packages.sprvfr recoveredValue302 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u232D_;
               com.spire.presentation.packages.sprfdr recoveredValue303 = ((com.spire.presentation.packages.sprvfr)(recoveredValue302)).spr_u2534_((int)(1));
               ((com.spire.presentation.packages.sprfdr)(recoveredValue303)).spr_u2020_ = 0.0F;
               com.spire.presentation.packages.sprvfr recoveredValue304 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u232D_;
               com.spire.presentation.packages.sprfdr recoveredValue305 = ((com.spire.presentation.packages.sprvfr)(recoveredValue304)).spr_u2534_((int)(1));
               com.spire.presentation.packages.sprcyq recoveredValue306 = ((com.spire.presentation.packages.sprfdr)(recoveredValue305)).spr_u201D_;
               com.spire.presentation.packages.sprbfr recoveredValue307 = com.spire.presentation.packages.sprbfr.spr_u201D_;
               ((com.spire.presentation.packages.sprcyq)(recoveredValue306)).spr_u2019_ = recoveredValue307;
               com.spire.presentation.packages.sprvfr recoveredValue308 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u232D_;
               com.spire.presentation.packages.sprfdr recoveredValue309 = ((com.spire.presentation.packages.sprvfr)(recoveredValue308)).spr_u2534_((int)(1));
               com.spire.presentation.packages.sproer recoveredValue310 = com.spire.presentation.packages.sproer.spr_u2026_;
               ((com.spire.presentation.packages.sprfdr)(recoveredValue309)).spr_u2026_ = recoveredValue310;
               
               break joinrecoveredValue284;
            } else {
               com.spire.presentation.packages.sprvfr recoveredValue312 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u232D_;
               com.spire.presentation.packages.sprfdr recoveredValue314 = new com.spire.presentation.packages.sprfdr();
               int recoveredValue315 = ((com.spire.presentation.packages.sprvfr)(recoveredValue312)).spr_u2159__u2539_((com.spire.presentation.packages.sprfdr)(recoveredValue314));
               com.spire.presentation.packages.sprvfr recoveredValue316 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u232D_;
               com.spire.presentation.packages.sprfdr recoveredValue317 = ((com.spire.presentation.packages.sprvfr)(recoveredValue316)).spr_u2534_((int)(0));
               ((com.spire.presentation.packages.sprfdr)(recoveredValue317)).spr_u2020_ = 0.0F;
               com.spire.presentation.packages.sprvfr recoveredValue318 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u232D_;
               com.spire.presentation.packages.sprfdr recoveredValue319 = ((com.spire.presentation.packages.sprvfr)(recoveredValue318)).spr_u2534_((int)(0));
               com.spire.presentation.packages.sprcyq recoveredValue320 = ((com.spire.presentation.packages.sprfdr)(recoveredValue319)).spr_u201D_;
               com.spire.presentation.packages.sprbfr recoveredValue321 = com.spire.presentation.packages.sprbfr.spr_u201D_;
               ((com.spire.presentation.packages.sprcyq)(recoveredValue320)).spr_u2019_ = recoveredValue321;
               com.spire.presentation.packages.sprvfr recoveredValue322 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue219)).spr_u232D_;
               com.spire.presentation.packages.sprfdr recoveredValue323 = ((com.spire.presentation.packages.sprvfr)(recoveredValue322)).spr_u2534_((int)(0));
               com.spire.presentation.packages.sproer recoveredValue324 = com.spire.presentation.packages.sproer.spr_u2026_;
               ((com.spire.presentation.packages.sprfdr)(recoveredValue323)).spr_u2026_ = recoveredValue324;
               
               break joinrecoveredValue284;
            }
            }
            super.spr_u232C__u2540_((com.spire.presentation.packages.sprdpz)(arg0));
            return;
         } else {
            java.lang.Object recoveredValue326 = ((java.util.Iterator)(recoveredValue59)).next();
            com.spire.presentation.packages.sprnyja recoveredValue327 = (com.spire.presentation.packages.sprnyja)((java.lang.Object)(recoveredValue326));
            com.spire.presentation.packages.sprnyja recoveredValue328 = recoveredValue327;
            java.lang.Object recoveredValue329 = ((com.spire.presentation.packages.sprnyja)(recoveredValue327)).getValue();
            com.spire.presentation.packages.spredz recoveredValue330 = (com.spire.presentation.packages.spredz)((java.lang.Object)(recoveredValue329));
            com.spire.presentation.packages.spredz recoveredValue331 = recoveredValue330;
            java.lang.String recoveredValue332 = ((com.spire.presentation.packages.spredz)(recoveredValue330)).spr_u2504__u21C7_();
            java.lang.String recoveredValue333 = ((com.spire.presentation.packages.sprzwba)(this)).getLinkPathLong();
            java.lang.String recoveredValue334 = com.spire.presentation.packages.spraqaa.spr_u2511__u25A5_((java.lang.String)(recoveredValue333));
            boolean recoveredValue335 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue332), (java.lang.String)(recoveredValue334));
            if ((recoveredValue335 ? 1 : 0) == 0) {
               com.spire.presentation.TriState recoveredValue336 = (com.spire.presentation.TriState)(recoveredValue60);
               recoveredValue60 = recoveredValue336;
               continue looprecoveredValue61;
            } else {
               java.lang.String recoveredValue337 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/video";
               java.lang.String recoveredValue338 = ((com.spire.presentation.packages.spredz)(recoveredValue331)).spr_u2583_();
               boolean recoveredValue339 = ((java.lang.String)(recoveredValue337)).equals((java.lang.Object)(recoveredValue338));
               if ((recoveredValue339 ? 1 : 0) == 0) {
                  com.spire.presentation.TriState recoveredValue340 = (com.spire.presentation.TriState)(recoveredValue60);
                  recoveredValue60 = recoveredValue340;
                  continue looprecoveredValue61;
               } else {
                  com.spire.presentation.TriState recoveredValue341 = ((com.spire.presentation.packages.spredz)(recoveredValue331)).spr_u2586__u258F_();
                  com.spire.presentation.TriState recoveredValue342 = recoveredValue341;
                  java.lang.Object recoveredValue343 = null;
                  java.lang.Object recoveredValue344 = null;
                  int recoveredValue345 = 1;
                  com.spire.presentation.packages.sprhfr recoveredValue346 = ((com.spire.presentation.Shape)(this)).spr_uFE3B_;
                  com.spire.presentation.packages.sprowy recoveredValue347 = (com.spire.presentation.packages.sprowy)((java.lang.Object)(recoveredValue346));
                  com.spire.presentation.packages.sprkyy recoveredValue348 = ((com.spire.presentation.packages.sprowy)(recoveredValue347)).spr_u2155__u2591_();
                  com.spire.presentation.packages.sprbgz recoveredValue349 = ((com.spire.presentation.packages.sprkyy)(recoveredValue348)).spr_u25A5__u2590_();
                  java.lang.String recoveredValue350 = "videoFile";
                  java.lang.String recoveredValue351 = "http://schemas.openxmlformats.org/drawingml/2006/main";
                  com.spire.presentation.packages.sprhfr recoveredValue352 = ((com.spire.presentation.packages.sprbgz)(recoveredValue349)).spr_u2120__u253A_((java.lang.String)(recoveredValue350), (java.lang.String)(recoveredValue351));
                  com.spire.presentation.packages.sprhfr recoveredValue353 = recoveredValue352;
                  com.spire.presentation.VideoData recoveredValue354 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u201D_;
                  com.spire.presentation.packages.spredz recoveredValue475;
                  com.spire.presentation.packages.spredz recoveredValue476;
                  int recoveredValue477;
                  com.spire.presentation.packages.sprhfr recoveredValue478;
                  joinrecoveredValue355: {
            if (recoveredValue354 == null) {
                     com.spire.presentation.packages.spredz recoveredValue356 = (com.spire.presentation.packages.spredz)((com.spire.presentation.packages.spredz)(recoveredValue343));
                     java.lang.Object recoveredValue357 = (java.lang.Object)((java.lang.Object)(recoveredValue344));
                     com.spire.presentation.packages.spredz recoveredValue380;
                     com.spire.presentation.packages.spredz recoveredValue381;
                     tryExitrecoveredValue358: {
               try {
                        com.spire.presentation.ActiveSlide recoveredValue359 = ((com.spire.presentation.packages.sprzwba)(this)).getParent();
                        com.spire.presentation.packages.sprnxy recoveredValue360 = ((com.spire.presentation.ActiveSlide)(recoveredValue359)).spr_u203B__u2591_();
                        com.spire.presentation.packages.sprpcz recoveredValue361 = ((com.spire.presentation.packages.sprnxy)(recoveredValue360)).spr_u322F__u20E0__u253B_();
                        java.lang.String recoveredValue362 = "http://schemas.microsoft.com/office/2007/relationships/media";
                        java.lang.String recoveredValue363 = ((com.spire.presentation.packages.sprzwba)(this)).getLinkPathLong();
                        java.lang.String recoveredValue364 = com.spire.presentation.packages.spraqaa.spr_u2511__u25A5_((java.lang.String)(recoveredValue363));
                        com.spire.presentation.packages.spredz recoveredValue365 = ((com.spire.presentation.packages.sprpcz)(recoveredValue361)).spr_u2109__u258F_((java.lang.String)(recoveredValue362), (java.lang.String)(recoveredValue364), (com.spire.presentation.TriState)(recoveredValue342));
                        com.spire.presentation.packages.spredz recoveredValue366 = recoveredValue365;
                        recoveredValue356 = (com.spire.presentation.packages.spredz)(recoveredValue366);
                        com.spire.presentation.ActiveSlide recoveredValue367 = ((com.spire.presentation.packages.sprzwba)(this)).getParent();
                        com.spire.presentation.packages.sprnxy recoveredValue368 = ((com.spire.presentation.ActiveSlide)(recoveredValue367)).spr_u203B__u2591_();
                        com.spire.presentation.packages.sprpcz recoveredValue369 = ((com.spire.presentation.packages.sprnxy)(recoveredValue368)).spr_u322F__u20E0__u253B_();
                        java.lang.String recoveredValue370 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/video";
                        java.lang.String recoveredValue371 = ((com.spire.presentation.packages.sprzwba)(this)).getLinkPathLong();
                        java.lang.String recoveredValue372 = com.spire.presentation.packages.spraqaa.spr_u2511__u25A5_((java.lang.String)(recoveredValue371));
                        com.spire.presentation.packages.spredz recoveredValue373 = ((com.spire.presentation.packages.sprpcz)(recoveredValue369)).spr_u2109__u258F_((java.lang.String)(recoveredValue370), (java.lang.String)(recoveredValue372), (com.spire.presentation.TriState)(recoveredValue342));
                        com.spire.presentation.packages.spredz recoveredValue374 = recoveredValue373;
                        recoveredValue357 = (java.lang.Object)(recoveredValue374);
                        recoveredValue380 = (com.spire.presentation.packages.spredz)(recoveredValue366);
               recoveredValue381 = (com.spire.presentation.packages.spredz)(recoveredValue374);
                        break tryExitrecoveredValue358;
                     } catch (java.lang.Exception recoveredValue376) {
                        com.spire.presentation.packages.spredz recoveredValue377 = recoveredValue356;
                        java.lang.Object recoveredValue378 = recoveredValue357;
                        ((java.lang.Exception)(recoveredValue376)).printStackTrace();
                        recoveredValue380 = (com.spire.presentation.packages.spredz)(recoveredValue377);
               recoveredValue381 = (com.spire.presentation.packages.spredz)((com.spire.presentation.packages.spredz)(recoveredValue378));
                        break tryExitrecoveredValue358;
                     }
                     }
                     com.spire.presentation.drawing.ExtensionList recoveredValue382 = ((com.spire.presentation.Shape)(this)).spr_u2243_;
                     java.lang.String recoveredValue383 = "{DAA4B4D4-6D71-4841-9C94-3DE7FCFB9230}";
                     com.spire.presentation.packages.sprhfr recoveredValue384 = ((com.spire.presentation.drawing.ExtensionList)(recoveredValue382)).spr_u253C__u253A_((java.lang.String)(recoveredValue383));
                     com.spire.presentation.packages.sprhfr recoveredValue385 = recoveredValue384;
                     if (recoveredValue384 == null) {
                        recoveredValue475 = (com.spire.presentation.packages.spredz)(recoveredValue380);
            recoveredValue476 = (com.spire.presentation.packages.spredz)(recoveredValue381);
            recoveredValue477 = (int)(recoveredValue345);
            recoveredValue478 = (com.spire.presentation.packages.sprhfr)(recoveredValue385);
                        break joinrecoveredValue355;
                     } else {
                        java.lang.String recoveredValue387 = "media";
                        java.lang.String recoveredValue388 = "http://schemas.microsoft.com/office/powerpoint/2010/main";
                        com.spire.presentation.packages.sprhfr recoveredValue389 = ((com.spire.presentation.packages.sprhfr)(recoveredValue385)).spr_u2120__u253A_((java.lang.String)(recoveredValue387), (java.lang.String)(recoveredValue388));
                        com.spire.presentation.packages.sprhfr recoveredValue390 = recoveredValue389;
                        if (recoveredValue389 == null) {
                           recoveredValue475 = (com.spire.presentation.packages.spredz)(recoveredValue380);
            recoveredValue476 = (com.spire.presentation.packages.spredz)(recoveredValue381);
            recoveredValue477 = (int)(recoveredValue345);
            recoveredValue478 = (com.spire.presentation.packages.sprhfr)(recoveredValue385);
                           break joinrecoveredValue355;
                        } else {
                           java.lang.String recoveredValue392 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u2122_;
                           if (recoveredValue392 == null) {
                              java.lang.String recoveredValue393 = "link";
                              java.lang.String recoveredValue394 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
                              ((com.spire.presentation.packages.sprhfr)(recoveredValue390)).spr_u2510__u253B_((java.lang.String)(recoveredValue393), (java.lang.String)(recoveredValue394));
                              recoveredValue475 = (com.spire.presentation.packages.spredz)(recoveredValue380);
            recoveredValue476 = (com.spire.presentation.packages.spredz)(recoveredValue381);
            recoveredValue477 = (int)(recoveredValue345);
            recoveredValue478 = (com.spire.presentation.packages.sprhfr)(recoveredValue385);
                              break joinrecoveredValue355;
                           } else {
                              java.lang.String recoveredValue396 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u2122_;
                              int recoveredValue397 = ((java.lang.String)(recoveredValue396)).length();
                              if (recoveredValue397 > 0) {
                                 recoveredValue475 = (com.spire.presentation.packages.spredz)(recoveredValue380);
            recoveredValue476 = (com.spire.presentation.packages.spredz)(recoveredValue381);
            recoveredValue477 = (int)(recoveredValue345);
            recoveredValue478 = (com.spire.presentation.packages.sprhfr)(recoveredValue385);
                                 break joinrecoveredValue355;
                              } else {
                                 java.lang.String recoveredValue399 = "link";
                                 java.lang.String recoveredValue400 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
                                 ((com.spire.presentation.packages.sprhfr)(recoveredValue390)).spr_u2510__u253B_((java.lang.String)(recoveredValue399), (java.lang.String)(recoveredValue400));
                                 recoveredValue475 = (com.spire.presentation.packages.spredz)(recoveredValue380);
            recoveredValue476 = (com.spire.presentation.packages.spredz)(recoveredValue381);
            recoveredValue477 = (int)(recoveredValue345);
            recoveredValue478 = (com.spire.presentation.packages.sprhfr)(recoveredValue385);
                                 break joinrecoveredValue355;
                              }
                           }
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue402 = (java.lang.Object)((java.lang.Object)(recoveredValue343));
                     com.spire.presentation.packages.spredz recoveredValue417;
                     tryExitrecoveredValue403: {
               try {
                        com.spire.presentation.ActiveSlide recoveredValue404 = ((com.spire.presentation.packages.sprzwba)(this)).getParent();
                        com.spire.presentation.packages.sprnxy recoveredValue405 = ((com.spire.presentation.ActiveSlide)(recoveredValue404)).spr_u203B__u2591_();
                        com.spire.presentation.packages.sprpcz recoveredValue406 = ((com.spire.presentation.packages.sprnxy)(recoveredValue405)).spr_u322F__u20E0__u253B_();
                        java.lang.String recoveredValue407 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/video";
                        com.spire.presentation.VideoData recoveredValue408 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u201D_;
                        java.lang.String recoveredValue409 = ((com.spire.presentation.VideoData)(recoveredValue408)).getPartName();
                        com.spire.presentation.TriState recoveredValue410 = com.spire.presentation.TriState.FALSE;
                        com.spire.presentation.packages.spredz recoveredValue411 = ((com.spire.presentation.packages.sprpcz)(recoveredValue406)).spr_u2109__u258F_((java.lang.String)(recoveredValue407), (java.lang.String)(recoveredValue409), (com.spire.presentation.TriState)(recoveredValue410));
                        com.spire.presentation.packages.spredz recoveredValue412 = recoveredValue411;
                        recoveredValue402 = (java.lang.Object)(recoveredValue412);
                        recoveredValue417 = (com.spire.presentation.packages.spredz)(recoveredValue412);
                        break tryExitrecoveredValue403;
                     } catch (java.lang.Exception recoveredValue414) {
                        java.lang.Object recoveredValue415 = recoveredValue402;
                        ((java.lang.Exception)(recoveredValue414)).printStackTrace();
                        recoveredValue417 = (com.spire.presentation.packages.spredz)((com.spire.presentation.packages.spredz)(recoveredValue415));
                        break tryExitrecoveredValue403;
                     }
                     }
                     java.lang.Object recoveredValue418 = null;
                     java.lang.Object recoveredValue419 = (java.lang.Object)((java.lang.Object)(recoveredValue418));
                     com.spire.presentation.packages.sprhfr recoveredValue435;
                     tryExitrecoveredValue420: {
               try {
                        com.spire.presentation.drawing.ExtensionList recoveredValue421 = ((com.spire.presentation.Shape)(this)).spr_u2243_;
                        java.lang.String recoveredValue422 = "{DAA4B4D4-6D71-4841-9C94-3DE7FCFB9230}";
                        com.spire.presentation.packages.sprhfr recoveredValue423 = ((com.spire.presentation.drawing.ExtensionList)(recoveredValue421)).spr_u2440__u2539_((java.lang.String)(recoveredValue422));
                        com.spire.presentation.packages.sprhfr recoveredValue424 = recoveredValue423;
                        recoveredValue419 = (java.lang.Object)(recoveredValue424);
                        recoveredValue435 = (com.spire.presentation.packages.sprhfr)(recoveredValue424);
                        break tryExitrecoveredValue420;
                     } catch (java.lang.IllegalAccessException recoveredValue426) {
                        java.lang.Object recoveredValue427 = recoveredValue419;
                        ((java.lang.IllegalAccessException)(recoveredValue426)).printStackTrace();
                        recoveredValue435 = (com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue427));
                        break tryExitrecoveredValue420;
                     } catch (java.lang.reflect.InvocationTargetException recoveredValue429) {
                        java.lang.Object recoveredValue430 = recoveredValue419;
                        ((java.lang.reflect.InvocationTargetException)(recoveredValue429)).printStackTrace();
                        recoveredValue435 = (com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue430));
                        break tryExitrecoveredValue420;
                     } catch (java.lang.InstantiationException recoveredValue432) {
                        java.lang.Object recoveredValue433 = recoveredValue419;
                        ((java.lang.InstantiationException)(recoveredValue432)).printStackTrace();
                        recoveredValue435 = (com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue433));
                        break tryExitrecoveredValue420;
                     }
                     }
                     java.lang.Object recoveredValue436 = null;
                     java.lang.Object recoveredValue437 = (java.lang.Object)((java.lang.Object)(recoveredValue436));
                     com.spire.presentation.packages.sprhfr recoveredValue453;
                     com.spire.presentation.packages.sprhfr recoveredValue454;
                     tryExitrecoveredValue438: {
               try {
                        java.lang.String recoveredValue439 = "media";
                        java.lang.String recoveredValue440 = "http://schemas.microsoft.com/office/powerpoint/2010/main";
                        com.spire.presentation.packages.sprhfr recoveredValue441 = ((com.spire.presentation.packages.sprhfr)(recoveredValue435)).spr_u232D__u253B_((java.lang.String)(recoveredValue439), (java.lang.String)(recoveredValue440));
                        com.spire.presentation.packages.sprhfr recoveredValue442 = recoveredValue441;
                        recoveredValue437 = (java.lang.Object)(recoveredValue442);
                        recoveredValue453 = (com.spire.presentation.packages.sprhfr)(recoveredValue442);
               recoveredValue454 = (com.spire.presentation.packages.sprhfr)(recoveredValue442);
                        break tryExitrecoveredValue438;
                     } catch (java.lang.IllegalAccessException recoveredValue444) {
                        java.lang.Object recoveredValue445 = recoveredValue437;
                        ((java.lang.IllegalAccessException)(recoveredValue444)).printStackTrace();
                        recoveredValue453 = (com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue445));
               recoveredValue454 = (com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue445));
                        break tryExitrecoveredValue438;
                     } catch (java.lang.reflect.InvocationTargetException recoveredValue447) {
                        java.lang.Object recoveredValue448 = recoveredValue437;
                        ((java.lang.reflect.InvocationTargetException)(recoveredValue447)).printStackTrace();
                        recoveredValue453 = (com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue448));
               recoveredValue454 = (com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue448));
                        break tryExitrecoveredValue438;
                     } catch (java.lang.InstantiationException recoveredValue450) {
                        java.lang.Object recoveredValue451 = recoveredValue437;
                        ((java.lang.InstantiationException)(recoveredValue450)).printStackTrace();
                        recoveredValue453 = (com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue451));
               recoveredValue454 = (com.spire.presentation.packages.sprhfr)((com.spire.presentation.packages.sprhfr)(recoveredValue451));
                        break tryExitrecoveredValue438;
                     }
                     }
                     int recoveredValue455 = (int)(recoveredValue345);
                     int recoveredValue473;
                     tryExitrecoveredValue456: {
               try {
                        java.lang.String recoveredValue457 = "embed";
                        java.lang.String recoveredValue458 = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
                        com.spire.presentation.ActiveSlide recoveredValue459 = ((com.spire.presentation.packages.sprzwba)(this)).getParent();
                        com.spire.presentation.packages.sprnxy recoveredValue460 = ((com.spire.presentation.ActiveSlide)(recoveredValue459)).spr_u203B__u2591_();
                        com.spire.presentation.packages.sprpcz recoveredValue461 = ((com.spire.presentation.packages.sprnxy)(recoveredValue460)).spr_u322F__u20E0__u253B_();
                        java.lang.String recoveredValue462 = "http://schemas.microsoft.com/office/2007/relationships/media";
                        com.spire.presentation.VideoData recoveredValue463 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u201D_;
                        java.lang.String recoveredValue464 = ((com.spire.presentation.VideoData)(recoveredValue463)).getPartName();
                        com.spire.presentation.TriState recoveredValue465 = com.spire.presentation.TriState.FALSE;
                        com.spire.presentation.packages.spredz recoveredValue466 = ((com.spire.presentation.packages.sprpcz)(recoveredValue461)).spr_u2109__u258F_((java.lang.String)(recoveredValue462), (java.lang.String)(recoveredValue464), (com.spire.presentation.TriState)(recoveredValue465));
                        java.lang.String recoveredValue467 = ((com.spire.presentation.packages.spredz)(recoveredValue466)).spr_u2539__u2018_();
                        ((com.spire.presentation.packages.sprhfr)(recoveredValue454)).spr_u250F__u253B_((java.lang.String)(recoveredValue457), (java.lang.String)(recoveredValue458), (java.lang.String)(recoveredValue467));
                        int recoveredValue468 = 0;
                        recoveredValue455 = (int)(recoveredValue468);
                        recoveredValue473 = (int)(recoveredValue468);
                        break tryExitrecoveredValue456;
                     } catch (java.lang.Exception recoveredValue470) {
                        int recoveredValue471 = recoveredValue455;
                        ((java.lang.Exception)(recoveredValue470)).printStackTrace();
                        recoveredValue473 = (int)(recoveredValue471);
                        break tryExitrecoveredValue456;
                     }
                     }
                     recoveredValue475 = (com.spire.presentation.packages.spredz)(recoveredValue417);
            recoveredValue476 = (com.spire.presentation.packages.spredz)((com.spire.presentation.packages.spredz)(recoveredValue344));
            recoveredValue477 = (int)(recoveredValue473);
            recoveredValue478 = (com.spire.presentation.packages.sprhfr)(recoveredValue435);
                     break joinrecoveredValue355;
                  }
                  }
                  ((com.spire.presentation.packages.spredz)(recoveredValue475)).spr_u2588__u2590_((boolean)(((1 & 1) != 0)));
                  joinrecoveredValue479: {
            if (recoveredValue477 == 0) {
                     java.lang.String recoveredValue480 = "link";
                     java.lang.String recoveredValue481 = com.spire.presentation.packages.sprnxy.spr_u2020_;
                     java.lang.String recoveredValue482 = ((com.spire.presentation.packages.spredz)(recoveredValue475)).spr_u2539__u2018_();
                     java.lang.String recoveredValue483 = ((com.spire.presentation.packages.sprhfr)(recoveredValue353)).spr_u252E__u253B_((java.lang.String)(recoveredValue480), (java.lang.String)(recoveredValue481), (java.lang.String)(recoveredValue482));
                     
                     break joinrecoveredValue479;
                  } else {
                     java.lang.String recoveredValue485 = "link";
                     java.lang.String recoveredValue486 = com.spire.presentation.packages.sprnxy.spr_u2020_;
                     java.lang.String recoveredValue487 = ((com.spire.presentation.packages.spredz)(recoveredValue476)).spr_u2539__u2018_();
                     java.lang.String recoveredValue488 = ((com.spire.presentation.packages.sprhfr)(recoveredValue353)).spr_u252E__u253B_((java.lang.String)(recoveredValue485), (java.lang.String)(recoveredValue486), (java.lang.String)(recoveredValue487));
                     
                     break joinrecoveredValue479;
                  }
                  }
                  com.spire.presentation.packages.sprpvy recoveredValue490 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u2586__u253F_();
                  com.spire.presentation.packages.sprukz recoveredValue491 = ((com.spire.presentation.packages.sprpvy)(recoveredValue490)).spr_u2506__u2591_();
                  java.lang.String recoveredValue492 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u2021_;
                  ((com.spire.presentation.packages.sprukz)(recoveredValue491)).spr_u201C_ = recoveredValue492;
                  com.spire.presentation.ActiveSlide recoveredValue493 = ((com.spire.presentation.packages.sprzwba)(this)).getSlide();
                  com.spire.presentation.ActiveSlide recoveredValue494 = recoveredValue493;
                  long recoveredValue495 = com.spire.presentation.packages.sprhjca.spr_u258C__u2157_((com.spire.presentation.ActiveSlide)(recoveredValue493));
                  long recoveredValue496 = recoveredValue495;
                  com.spire.presentation.packages.sprpar recoveredValue498 = new com.spire.presentation.packages.sprpar();
                  com.spire.presentation.packages.sprpar recoveredValue499 = recoveredValue498;
                  com.spire.presentation.VideoPlayMode recoveredValue500 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u201C_;
                  com.spire.presentation.VideoPlayMode recoveredValue501 = com.spire.presentation.VideoPlayMode.PRESENTATION;
                  joinrecoveredValue502: {
            if (((java.lang.Object)(recoveredValue500)) != ((java.lang.Object)(recoveredValue501))) {
                     
                     break joinrecoveredValue502;
                  } else {
                     ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue499)).spr_u2031_ = 999L;
                     
                     break joinrecoveredValue502;
                  }
                  }
                  com.spire.presentation.packages.sprbyq recoveredValue505 = ((com.spire.presentation.ActiveSlide)(recoveredValue494)).spr_u2042_;
                  com.spire.presentation.drawing.timeline.TimeNodes recoveredValue506 = ((com.spire.presentation.packages.sprbyq)(recoveredValue505)).spr_u253D__u2539_();
                  com.spire.presentation.drawing.timeline.TimeNode recoveredValue507 = ((com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue506)).get((int)(0));
                  com.spire.presentation.drawing.timeline.TimeNodes recoveredValue508 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue507)).getChildNodes();
                  int recoveredValue509 = ((com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue508)).spr_u2538__u253A_((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499));
                  long recoveredValue510 = (recoveredValue496 + 1L);
                  long recoveredValue511 = recoveredValue510;
                  long recoveredValue512 = (recoveredValue510 & 4294967295L);
                  ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u232B_ = recoveredValue512;
                  ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u222E_ = 1.0F;
                  ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u2013_ = 0.0F;
                  ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u2042_ = 0.0F;
                  ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u2022_ = ((0 & 1) != 0);
                  com.spire.presentation.packages.sprcdr recoveredValue513 = com.spire.presentation.packages.sprcdr.spr_u2031_;
                  ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u201C_ = recoveredValue513;
                  ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u00AC_ = java.lang.Float.intBitsToFloat(2143289344);
                  boolean recoveredValue514 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u2031_;
                  com.spire.presentation.packages.sprler recoveredValue520;
                  joinrecoveredValue515: {
            if ((recoveredValue514 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprler recoveredValue516 = com.spire.presentation.packages.sprler.spr_u2031_;
                     recoveredValue520 = (com.spire.presentation.packages.sprler)(recoveredValue516);
                     break joinrecoveredValue515;
                  } else {
                     com.spire.presentation.packages.sprler recoveredValue518 = com.spire.presentation.packages.sprler.spr_u2026_;
                     recoveredValue520 = (com.spire.presentation.packages.sprler)(recoveredValue518);
                     break joinrecoveredValue515;
                  }
                  }
                  ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u232C_ = recoveredValue520;
                  boolean recoveredValue521 = ((com.spire.presentation.packages.sprzwba)(this)).getFullScreenMode();
                  ((com.spire.presentation.packages.sprpar)(recoveredValue499)).spr_u2031_ = recoveredValue521;
                  com.spire.presentation.AudioVolumeType recoveredValue522 = ((com.spire.presentation.packages.sprzwba)(this)).getVolume();
                  com.spire.presentation.AudioVolumeType recoveredValue523 = com.spire.presentation.AudioVolumeType.MUTE;
                  joinrecoveredValue524: {
            if (((java.lang.Object)(recoveredValue522)) != ((java.lang.Object)(recoveredValue523))) {
                     
                     break joinrecoveredValue524;
                  } else {
                     ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue499)).spr_u2026_ = ((0 & 1) != 0);
                     
                     break joinrecoveredValue524;
                  }
                  }
                  com.spire.presentation.AudioVolumeType recoveredValue527 = ((com.spire.presentation.packages.sprzwba)(this)).getVolume();
                  com.spire.presentation.AudioVolumeType recoveredValue528 = com.spire.presentation.AudioVolumeType.MIXED;
                  joinrecoveredValue529: {
            if (((java.lang.Object)(recoveredValue527)) == ((java.lang.Object)(recoveredValue528))) {
                     
                     break joinrecoveredValue529;
                  } else {
                     float[] recoveredValue531 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u2046_;
                     com.spire.presentation.AudioVolumeType recoveredValue532 = ((com.spire.presentation.packages.sprzwba)(this)).getVolume();
                     int recoveredValue533 = ((com.spire.presentation.AudioVolumeType)(recoveredValue532)).getValue();
                     float recoveredValue534 = recoveredValue531[recoveredValue533];
                     ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue499)).spr_u2018_ = recoveredValue534;
                     
                     break joinrecoveredValue529;
                  }
                  }
                  com.spire.presentation.TriState recoveredValue536 = com.spire.presentation.TriState.FALSE;
                  ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u203C_ = recoveredValue536;
                  com.spire.presentation.packages.sprcyq recoveredValue537 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue499)).spr_u2020_;
                  com.spire.presentation.packages.sprbfr recoveredValue538 = com.spire.presentation.packages.sprbfr.spr_u00B6_;
                  ((com.spire.presentation.packages.sprcyq)(recoveredValue537)).spr_u2019_ = recoveredValue538;
                  com.spire.presentation.packages.sprcyq recoveredValue539 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue499)).spr_u2020_;
                  long recoveredValue540 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u2120__u253E_();
                  java.lang.String recoveredValue541 = java.lang.Long.toString((long)(recoveredValue540));
                  ((com.spire.presentation.packages.sprcyq)(recoveredValue539)).spr_u2013_ = recoveredValue541;
                  boolean recoveredValue542 = ((com.spire.presentation.packages.sprzwba)(this)).getHideAtShowing();
                  int recoveredValue546;
                  joinrecoveredValue543: {
            if ((recoveredValue542 ? 1 : 0) != 0) {
                     recoveredValue546 = (int)(0);
                     break joinrecoveredValue543;
                  } else {
                     recoveredValue546 = (int)(1);
                     break joinrecoveredValue543;
                  }
                  }
                  ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue499)).spr_u201D_ = ((recoveredValue546 & 1) != 0);
                  boolean recoveredValue547 = ((com.spire.presentation.packages.sprzwba)(this)).getPlayLoopMode();
                  float recoveredValue551;
                  joinrecoveredValue548: {
            if ((recoveredValue547 ? 1 : 0) == 0) {
                     recoveredValue551 = (float)(1.0F);
                     break joinrecoveredValue548;
                  } else {
                     recoveredValue551 = (float)(java.lang.Float.intBitsToFloat(2139095040));
                     break joinrecoveredValue548;
                  }
                  }
                  ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u2046_ = recoveredValue551;
                  com.spire.presentation.packages.sprvfr recoveredValue552 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u2019_;
                  com.spire.presentation.packages.sprfdr recoveredValue554 = new com.spire.presentation.packages.sprfdr();
                  int recoveredValue555 = ((com.spire.presentation.packages.sprvfr)(recoveredValue552)).spr_u2159__u2539_((com.spire.presentation.packages.sprfdr)(recoveredValue554));
                  com.spire.presentation.packages.sprvfr recoveredValue556 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u2019_;
                  com.spire.presentation.packages.sprfdr recoveredValue557 = ((com.spire.presentation.packages.sprvfr)(recoveredValue556)).spr_u2534_((int)(0));
                  ((com.spire.presentation.packages.sprfdr)(recoveredValue557)).spr_u2020_ = java.lang.Float.intBitsToFloat(2139095040);
                  com.spire.presentation.packages.sprvfr recoveredValue558 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u2019_;
                  com.spire.presentation.packages.sprfdr recoveredValue559 = ((com.spire.presentation.packages.sprvfr)(recoveredValue558)).spr_u2534_((int)(0));
                  com.spire.presentation.packages.sprcyq recoveredValue560 = ((com.spire.presentation.packages.sprfdr)(recoveredValue559)).spr_u201D_;
                  com.spire.presentation.packages.sprbfr recoveredValue561 = com.spire.presentation.packages.sprbfr.spr_u2026_;
                  ((com.spire.presentation.packages.sprcyq)(recoveredValue560)).spr_u2019_ = recoveredValue561;
                  com.spire.presentation.VideoPlayMode recoveredValue562 = ((com.spire.presentation.packages.sprzwba)(this)).spr_u201C_;
                  com.spire.presentation.VideoPlayMode recoveredValue563 = com.spire.presentation.VideoPlayMode.PRESENTATION;
                  joinrecoveredValue564: {
            if (((java.lang.Object)(recoveredValue562)) != ((java.lang.Object)(recoveredValue563))) {
                     com.spire.presentation.packages.sprvfr recoveredValue565 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u232D_;
                     com.spire.presentation.packages.sprfdr recoveredValue567 = new com.spire.presentation.packages.sprfdr();
                     int recoveredValue568 = ((com.spire.presentation.packages.sprvfr)(recoveredValue565)).spr_u2159__u2539_((com.spire.presentation.packages.sprfdr)(recoveredValue567));
                     com.spire.presentation.packages.sprvfr recoveredValue569 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u232D_;
                     com.spire.presentation.packages.sprfdr recoveredValue570 = ((com.spire.presentation.packages.sprvfr)(recoveredValue569)).spr_u2534_((int)(0));
                     ((com.spire.presentation.packages.sprfdr)(recoveredValue570)).spr_u2020_ = 0.0F;
                     com.spire.presentation.packages.sprvfr recoveredValue571 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u232D_;
                     com.spire.presentation.packages.sprfdr recoveredValue572 = ((com.spire.presentation.packages.sprvfr)(recoveredValue571)).spr_u2534_((int)(0));
                     com.spire.presentation.packages.sprcyq recoveredValue573 = ((com.spire.presentation.packages.sprfdr)(recoveredValue572)).spr_u201D_;
                     com.spire.presentation.packages.sprbfr recoveredValue574 = com.spire.presentation.packages.sprbfr.spr_u201D_;
                     ((com.spire.presentation.packages.sprcyq)(recoveredValue573)).spr_u2019_ = recoveredValue574;
                     com.spire.presentation.packages.sprvfr recoveredValue575 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u232D_;
                     com.spire.presentation.packages.sprfdr recoveredValue576 = ((com.spire.presentation.packages.sprvfr)(recoveredValue575)).spr_u2534_((int)(0));
                     com.spire.presentation.packages.sproer recoveredValue577 = com.spire.presentation.packages.sproer.spr_u203C_;
                     ((com.spire.presentation.packages.sprfdr)(recoveredValue576)).spr_u2026_ = recoveredValue577;
                     com.spire.presentation.packages.sprvfr recoveredValue578 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u232D_;
                     com.spire.presentation.packages.sprfdr recoveredValue580 = new com.spire.presentation.packages.sprfdr();
                     int recoveredValue581 = ((com.spire.presentation.packages.sprvfr)(recoveredValue578)).spr_u2159__u2539_((com.spire.presentation.packages.sprfdr)(recoveredValue580));
                     com.spire.presentation.packages.sprvfr recoveredValue582 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u232D_;
                     com.spire.presentation.packages.sprfdr recoveredValue583 = ((com.spire.presentation.packages.sprvfr)(recoveredValue582)).spr_u2534_((int)(1));
                     ((com.spire.presentation.packages.sprfdr)(recoveredValue583)).spr_u2020_ = 0.0F;
                     com.spire.presentation.packages.sprvfr recoveredValue584 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u232D_;
                     com.spire.presentation.packages.sprfdr recoveredValue585 = ((com.spire.presentation.packages.sprvfr)(recoveredValue584)).spr_u2534_((int)(1));
                     com.spire.presentation.packages.sprcyq recoveredValue586 = ((com.spire.presentation.packages.sprfdr)(recoveredValue585)).spr_u201D_;
                     com.spire.presentation.packages.sprbfr recoveredValue587 = com.spire.presentation.packages.sprbfr.spr_u201D_;
                     ((com.spire.presentation.packages.sprcyq)(recoveredValue586)).spr_u2019_ = recoveredValue587;
                     com.spire.presentation.packages.sprvfr recoveredValue588 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u232D_;
                     com.spire.presentation.packages.sprfdr recoveredValue589 = ((com.spire.presentation.packages.sprvfr)(recoveredValue588)).spr_u2534_((int)(1));
                     com.spire.presentation.packages.sproer recoveredValue590 = com.spire.presentation.packages.sproer.spr_u2026_;
                     ((com.spire.presentation.packages.sprfdr)(recoveredValue589)).spr_u2026_ = recoveredValue590;
                     
                     break joinrecoveredValue564;
                  } else {
                     com.spire.presentation.packages.sprvfr recoveredValue592 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u232D_;
                     com.spire.presentation.packages.sprfdr recoveredValue594 = new com.spire.presentation.packages.sprfdr();
                     int recoveredValue595 = ((com.spire.presentation.packages.sprvfr)(recoveredValue592)).spr_u2159__u2539_((com.spire.presentation.packages.sprfdr)(recoveredValue594));
                     com.spire.presentation.packages.sprvfr recoveredValue596 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u232D_;
                     com.spire.presentation.packages.sprfdr recoveredValue597 = ((com.spire.presentation.packages.sprvfr)(recoveredValue596)).spr_u2534_((int)(0));
                     ((com.spire.presentation.packages.sprfdr)(recoveredValue597)).spr_u2020_ = 0.0F;
                     com.spire.presentation.packages.sprvfr recoveredValue598 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u232D_;
                     com.spire.presentation.packages.sprfdr recoveredValue599 = ((com.spire.presentation.packages.sprvfr)(recoveredValue598)).spr_u2534_((int)(0));
                     com.spire.presentation.packages.sprcyq recoveredValue600 = ((com.spire.presentation.packages.sprfdr)(recoveredValue599)).spr_u201D_;
                     com.spire.presentation.packages.sprbfr recoveredValue601 = com.spire.presentation.packages.sprbfr.spr_u201D_;
                     ((com.spire.presentation.packages.sprcyq)(recoveredValue600)).spr_u2019_ = recoveredValue601;
                     com.spire.presentation.packages.sprvfr recoveredValue602 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue499)).spr_u232D_;
                     com.spire.presentation.packages.sprfdr recoveredValue603 = ((com.spire.presentation.packages.sprvfr)(recoveredValue602)).spr_u2534_((int)(0));
                     com.spire.presentation.packages.sproer recoveredValue604 = com.spire.presentation.packages.sproer.spr_u2026_;
                     ((com.spire.presentation.packages.sprfdr)(recoveredValue603)).spr_u2026_ = recoveredValue604;
                     
                     break joinrecoveredValue564;
                  }
                  }
                  super.spr_u232C__u2540_((com.spire.presentation.packages.sprdpz)(arg0));
                  return;
               }
            }
         }
      }
   }

   @Override
   public boolean getPlayLoopMode() {
      return this.spr_u2020_;
   }

   @Override
   public void setHideAtShowing(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   @Override
   public VideoPlayMode getPlayMode() {
      return this.spr_u201C_;
   }

   public void spr_u25D0__u3028_/* $VF was: spr◐〨 */() throws Exception {
      spreen a;
      if ((
            a = spreen.spr_u2591__u2501_/* $VF was: spr░━ */(
               sprzwba.class.getResourceAsStream(spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\n!\u0004a\u001a>\u0000<\fa\u0019<\f=\f \u001d/\u001d'\u0006 F~Y{"))
            )
         )
         == null) {
         throw new AppException(sprmpd.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\\_ALPJ@\u000fVJW@Q]GJ\u0004KKJW\u000fJ@P\u000fAWM\\P\u0001"));
      }

      this.getPictureFill()
         .getPicture()
         .setEmbedImage(
            this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u251C__u2155_/* $VF was: spr├⅕ */().spr_u258B__u3004_/* $VF was: spr▋〄 */(sprgmja.spr_u21C7__u201C_/* $VF was: spr⇇“ */(a))
         );
   }

   @Override
   public IImageData getEmbedImage() {
      return this.getPictureFill().getPicture().getEmbedImage();
   }

   @Override
   public void spr_u2551__u253F_(com.spire.presentation.packages.spragp arg0) {
      com.spire.presentation.ActiveSlide recoveredValue0 = ((com.spire.presentation.packages.sprzwba)(this)).getSlide();
      com.spire.presentation.ActiveSlide recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = null;
      com.spire.presentation.packages.sprbyq recoveredValue3 = ((com.spire.presentation.ActiveSlide)(recoveredValue1)).spr_u2042_;
      com.spire.presentation.drawing.timeline.TimeNodes recoveredValue4 = ((com.spire.presentation.packages.sprbyq)(recoveredValue3)).spr_u253D__u2539_();
      com.spire.presentation.drawing.timeline.TimeNode[] recoveredValue5 = com.spire.presentation.drawing.timeline.TimeNode.spr_u2153__u2539_((com.spire.presentation.drawing.timeline.TimeNodes)(recoveredValue4), (com.spire.presentation.Shape)(this));
      com.spire.presentation.drawing.timeline.TimeNode[] recoveredValue6 = recoveredValue5;
      com.spire.presentation.VideoPlayMode recoveredValue7 = com.spire.presentation.VideoPlayMode.MIXED;
      ((com.spire.presentation.packages.sprzwba)(this)).spr_u201C_ = recoveredValue7;
      com.spire.presentation.drawing.timeline.TimeNode[] recoveredValue8 = recoveredValue6;
      int recoveredValue9 = recoveredValue6.length;
      int recoveredValue10 = recoveredValue9;
      int recoveredValue11 = 0;
      com.spire.presentation.packages.sprpar recoveredValue12 = (com.spire.presentation.packages.sprpar)((com.spire.presentation.packages.sprpar)(recoveredValue2));
      int recoveredValue13 = (int)(recoveredValue11);
      int recoveredValue14 = (int)(0);
      looprecoveredValue15: while (true) {
         if (recoveredValue14 >= recoveredValue10) {
            return;
         } else {
            com.spire.presentation.drawing.timeline.TimeNode recoveredValue16 = recoveredValue8[recoveredValue13];
            com.spire.presentation.drawing.timeline.TimeNode recoveredValue17 = recoveredValue16;
            boolean recoveredValue18 = ((java.lang.Object)(recoveredValue16) instanceof com.spire.presentation.packages.sprpar);
            com.spire.presentation.packages.sprpar recoveredValue60;
            joinrecoveredValue19: {
      if ((recoveredValue18 ? 1 : 0) == 0) {
               recoveredValue60 = (com.spire.presentation.packages.sprpar)(recoveredValue12);
               break joinrecoveredValue19;
            } else {
               com.spire.presentation.packages.sprpar recoveredValue21 = (com.spire.presentation.packages.sprpar)((java.lang.Object)(recoveredValue17));
               com.spire.presentation.packages.sprpar recoveredValue22 = recoveredValue21;
               boolean recoveredValue23 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue22)).spr_u201D_;
               int recoveredValue27;
               joinrecoveredValue24: {
         if ((recoveredValue23 ? 1 : 0) != 0) {
                  recoveredValue27 = (int)(0);
                  break joinrecoveredValue24;
               } else {
                  recoveredValue27 = (int)(1);
                  break joinrecoveredValue24;
               }
               }
               ((com.spire.presentation.packages.sprzwba)(this)).setHideAtShowing((boolean)(((recoveredValue27 & 1) != 0)));
               float recoveredValue28 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue22)).spr_u2046_;
               int recoveredValue29 = (recoveredValue28 > java.lang.Float.intBitsToFloat(2139095040) ? 1 : recoveredValue28 == java.lang.Float.intBitsToFloat(2139095040) ? 0 : -1);
               int recoveredValue33;
               joinrecoveredValue30: {
         if (recoveredValue29 != 0) {
                  recoveredValue33 = (int)(0);
                  break joinrecoveredValue30;
               } else {
                  recoveredValue33 = (int)(1);
                  break joinrecoveredValue30;
               }
               }
               ((com.spire.presentation.packages.sprzwba)(this)).setPlayLoopMode((boolean)(((recoveredValue33 & 1) != 0)));
               boolean recoveredValue34 = ((com.spire.presentation.packages.sprpar)(recoveredValue22)).spr_u2031_;
               ((com.spire.presentation.packages.sprzwba)(this)).setFullScreenMode((boolean)(recoveredValue34));
               com.spire.presentation.packages.sprler recoveredValue35 = ((com.spire.presentation.drawing.timeline.TimeNode)(recoveredValue22)).spr_u232C_;
               com.spire.presentation.packages.sprler recoveredValue36 = com.spire.presentation.packages.sprler.spr_u2026_;
               int recoveredValue40;
               joinrecoveredValue37: {
         if (((java.lang.Object)(recoveredValue35)) != ((java.lang.Object)(recoveredValue36))) {
                  recoveredValue40 = (int)(0);
                  break joinrecoveredValue37;
               } else {
                  recoveredValue40 = (int)(1);
                  break joinrecoveredValue37;
               }
               }
               ((com.spire.presentation.packages.sprzwba)(this)).setRewindVideo((boolean)(((recoveredValue40 & 1) != 0)));
               boolean recoveredValue41 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue22)).spr_u2026_;
               if ((recoveredValue41 ? 1 : 0) == 0) {
                  float recoveredValue42 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue22)).spr_u2018_;
                  double recoveredValue43 = (double)(recoveredValue42);
                  int recoveredValue44 = (recoveredValue43 > 0.8D ? 1 : recoveredValue43 == 0.8D ? 0 : -1);
                  if (recoveredValue44 < 0) {
                     float recoveredValue45 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue22)).spr_u2018_;
                     double recoveredValue46 = (double)(recoveredValue45);
                     int recoveredValue47 = (recoveredValue46 > 0.5D ? 1 : recoveredValue46 == 0.5D ? 0 : -1);
                     if (recoveredValue47 < 0) {
                        float recoveredValue48 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue22)).spr_u2018_;
                        double recoveredValue49 = (double)(recoveredValue48);
                        int recoveredValue50 = (recoveredValue49 > 0.2D ? 1 : recoveredValue49 == 0.2D ? 0 : -1);
                        if (recoveredValue50 < 0) {
                           recoveredValue60 = (com.spire.presentation.packages.sprpar)(recoveredValue22);
                           break joinrecoveredValue19;
                        } else {
                           com.spire.presentation.AudioVolumeType recoveredValue52 = com.spire.presentation.AudioVolumeType.LOW;
                           ((com.spire.presentation.packages.sprzwba)(this)).spr_u2022_ = recoveredValue52;
                           recoveredValue60 = (com.spire.presentation.packages.sprpar)(recoveredValue22);
                           break joinrecoveredValue19;
                        }
                     } else {
                        com.spire.presentation.AudioVolumeType recoveredValue54 = com.spire.presentation.AudioVolumeType.MEDIUM;
                        ((com.spire.presentation.packages.sprzwba)(this)).spr_u2022_ = recoveredValue54;
                        recoveredValue60 = (com.spire.presentation.packages.sprpar)(recoveredValue22);
                        break joinrecoveredValue19;
                     }
                  } else {
                     com.spire.presentation.AudioVolumeType recoveredValue56 = com.spire.presentation.AudioVolumeType.LOUD;
                     ((com.spire.presentation.packages.sprzwba)(this)).spr_u2022_ = recoveredValue56;
                     recoveredValue60 = (com.spire.presentation.packages.sprpar)(recoveredValue22);
                     break joinrecoveredValue19;
                  }
               } else {
                  com.spire.presentation.AudioVolumeType recoveredValue58 = com.spire.presentation.AudioVolumeType.MUTE;
                  ((com.spire.presentation.packages.sprzwba)(this)).spr_u2022_ = recoveredValue58;
                  recoveredValue60 = (com.spire.presentation.packages.sprpar)(recoveredValue22);
                  break joinrecoveredValue19;
               }
            }
            }
            com.spire.presentation.packages.sprwvn recoveredValue62 = new com.spire.presentation.packages.sprwvn();
            com.spire.presentation.packages.sprwvn recoveredValue63 = recoveredValue62;
            com.spire.presentation.ActiveSlide recoveredValue64 = ((com.spire.presentation.packages.sprzwba)(this)).getSlide();
            com.spire.presentation.drawing.animation.TimeLine recoveredValue65 = ((com.spire.presentation.ActiveSlide)(recoveredValue64)).getTimeline();
            com.spire.presentation.drawing.animation.SequenceCollection recoveredValue66 = ((com.spire.presentation.drawing.animation.TimeLine)(recoveredValue65)).getInteractiveSequences();
            java.util.Iterator recoveredValue67 = ((java.lang.Iterable)(recoveredValue66)).iterator();
            java.util.Iterator recoveredValue68 = recoveredValue67;
            looprecoveredValue69: while (true) {
               boolean recoveredValue70 = ((java.util.Iterator)(recoveredValue68)).hasNext();
               if ((recoveredValue70 ? 1 : 0) == 0) {
                  com.spire.presentation.ActiveSlide recoveredValue71 = ((com.spire.presentation.packages.sprzwba)(this)).getSlide();
                  com.spire.presentation.drawing.animation.TimeLine recoveredValue72 = ((com.spire.presentation.ActiveSlide)(recoveredValue71)).getTimeline();
                  com.spire.presentation.collections.AnimationEffectCollection recoveredValue73 = ((com.spire.presentation.drawing.animation.TimeLine)(recoveredValue72)).getMainSequence();
                  com.spire.presentation.packages.sprwvn recoveredValue74 = ((com.spire.presentation.collections.AnimationEffectCollection)(recoveredValue73)).spr_u2529__u3020_((com.spire.presentation.IShape)(this));
                  com.spire.presentation.packages.sprwvn recoveredValue75 = recoveredValue74;
                  int recoveredValue76 = ((com.spire.presentation.packages.sprwvn)(recoveredValue74)).size();
                  joinrecoveredValue77: {
            if (recoveredValue76 != 1) {
                     int recoveredValue78 = ((com.spire.presentation.packages.sprwvn)(recoveredValue63)).size();
                     joinrecoveredValue79: {
               if (recoveredValue78 != 1) {
                        
                        break joinrecoveredValue79;
                     } else {
                        com.spire.presentation.VideoPlayMode recoveredValue81 = com.spire.presentation.VideoPlayMode.ON_CLICK;
                        ((com.spire.presentation.packages.sprzwba)(this)).spr_u201C_ = recoveredValue81;
                        
                        break joinrecoveredValue79;
                     }
                     }
                     
                     break joinrecoveredValue77;
                  } else {
                     int recoveredValue84 = ((com.spire.presentation.packages.sprwvn)(recoveredValue63)).size();
                     if (recoveredValue84 != 1) {
                        int recoveredValue85 = ((com.spire.presentation.packages.sprwvn)(recoveredValue63)).size();
                        joinrecoveredValue86: {
                  if (recoveredValue85 != 1) {
                           
                           break joinrecoveredValue86;
                        } else {
                           com.spire.presentation.VideoPlayMode recoveredValue88 = com.spire.presentation.VideoPlayMode.ON_CLICK;
                           ((com.spire.presentation.packages.sprzwba)(this)).spr_u201C_ = recoveredValue88;
                           
                           break joinrecoveredValue86;
                        }
                        }
                        
                        break joinrecoveredValue77;
                     } else {
                        if (recoveredValue60 == null) {
                           com.spire.presentation.VideoPlayMode recoveredValue91 = com.spire.presentation.VideoPlayMode.AUTO;
                           ((com.spire.presentation.packages.sprzwba)(this)).spr_u201C_ = recoveredValue91;
                           
                           break joinrecoveredValue77;
                        } else {
                           long recoveredValue93 = ((com.spire.presentation.drawing.timeline.TimeNodeMedia)(recoveredValue60)).spr_u2031_;
                           long recoveredValue94 = (recoveredValue93 & 4294967295L);
                           int recoveredValue95 = (recoveredValue94 > 999L ? 1 : recoveredValue94 == 999L ? 0 : -1);
                           com.spire.presentation.VideoPlayMode recoveredValue101;
                           joinrecoveredValue96: {
                     if (recoveredValue95 != 0) {
                              com.spire.presentation.VideoPlayMode recoveredValue97 = com.spire.presentation.VideoPlayMode.AUTO;
                              recoveredValue101 = (com.spire.presentation.VideoPlayMode)(recoveredValue97);
                              break joinrecoveredValue96;
                           } else {
                              com.spire.presentation.VideoPlayMode recoveredValue99 = com.spire.presentation.VideoPlayMode.PRESENTATION;
                              recoveredValue101 = (com.spire.presentation.VideoPlayMode)(recoveredValue99);
                              break joinrecoveredValue96;
                           }
                           }
                           ((com.spire.presentation.packages.sprzwba)(this)).spr_u201C_ = recoveredValue101;
                           
                           break joinrecoveredValue77;
                        }
                     }
                  }
                  }
                  joinrecoveredValue103: {
            if (recoveredValue60 != null) {
                     
                     break joinrecoveredValue103;
                  } else {
                     com.spire.presentation.AudioVolumeType recoveredValue105 = com.spire.presentation.AudioVolumeType.MIXED;
                     ((com.spire.presentation.packages.sprzwba)(this)).spr_u2022_ = recoveredValue105;
                     
                     break joinrecoveredValue103;
                  }
                  }
                  int recoveredValue107 = recoveredValue13 + (1);
                  com.spire.presentation.packages.sprpar recoveredValue108 = (com.spire.presentation.packages.sprpar)(recoveredValue60);
                  int recoveredValue109 = (int)(recoveredValue107);
                  int recoveredValue110 = (int)(recoveredValue107);
                  recoveredValue12 = recoveredValue108;
                  recoveredValue13 = recoveredValue109;
                  recoveredValue14 = recoveredValue110;
                  continue looprecoveredValue15;
               } else {
                  java.lang.Object recoveredValue111 = ((java.util.Iterator)(recoveredValue68)).next();
                  com.spire.presentation.collections.AnimationEffectCollection recoveredValue112 = (com.spire.presentation.collections.AnimationEffectCollection)((java.lang.Object)(recoveredValue111));
                  com.spire.presentation.packages.sprwvn recoveredValue113 = ((com.spire.presentation.collections.AnimationEffectCollection)(recoveredValue112)).spr_u2529__u3020_((com.spire.presentation.IShape)(this));
                  java.util.Iterator recoveredValue114 = ((java.lang.Iterable)(recoveredValue113)).iterator();
                  java.util.Iterator recoveredValue115 = recoveredValue114;
                  java.util.Iterator recoveredValue116 = (java.util.Iterator)(recoveredValue114);
                  looprecoveredValue117: while (true) {
                     boolean recoveredValue118 = ((java.util.Iterator)(recoveredValue116)).hasNext();
                     if ((recoveredValue118 ? 1 : 0) == 0) {
                        continue looprecoveredValue69;
                     } else {
                        java.lang.Object recoveredValue119 = ((java.util.Iterator)(recoveredValue115)).next();
                        com.spire.presentation.drawing.animation.AnimationEffect recoveredValue120 = (com.spire.presentation.drawing.animation.AnimationEffect)((java.lang.Object)(recoveredValue119));
                        com.spire.presentation.drawing.animation.AnimationEffect recoveredValue121 = recoveredValue120;
                        int recoveredValue122 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue63), (java.lang.Object)(recoveredValue121));
                        java.util.Iterator recoveredValue123 = (java.util.Iterator)(recoveredValue115);
                        recoveredValue116 = recoveredValue123;
                        continue looprecoveredValue117;
                     }
                  }
               }
            }
         }
      }
   }

   public sprzwba(ActiveSlide activeslide, sprowy sprowy) throws Exception {
      super(activeslide, sprowy);
      this.spr_u2022_ = AudioVolumeType.MIXED;
      float[] afloat = new float[4];
      boolean flag = true;
      afloat[0] = 0.0F;
      afloat[1] = 0.2F;
      afloat[2] = 0.5F;
      afloat[3] = 0.8F;
      this.spr_u2046_ = afloat;
      sprkyq a = sprowy.spr_u2326__u253B_/* $VF was: spr⌦┻ */();
      String s = sprowy.spr_u2155__u2591_/* $VF was: spr⅕░ */()
         .spr_u25A5__u2590_/* $VF was: spr▥▐ */()
         .spr_u2120__u253A_/* $VF was: spr℠┺ */("videoFile", "http://schemas.openxmlformats.org/drawingml/2006/main")
         .spr_u258B__u253B_/* $VF was: spr▋┻ */("link", sprnxy.spr_u2020_);
      String ax = null;
      sprhfr axx;
      if ((axx = this.spr_u2243_.spr_u253C__u253A_/* $VF was: spr┼┺ */("{DAA4B4D4-6D71-4841-9C94-3DE7FCFB9230}")) != null
         && (axx = axx.spr_u2120__u253A_/* $VF was: spr℠┺ */("media", "http://schemas.microsoft.com/office/powerpoint/2010/main")) != null) {
         if (axx.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */("embed", "http://schemas.openxmlformats.org/officeDocument/2006/relationships")) {
            ax = axx.spr_u258B__u253B_/* $VF was: spr▋┻ */("embed", "http://schemas.openxmlformats.org/officeDocument/2006/relationships");
         }

         if (axx.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */("link", "http://schemas.openxmlformats.org/officeDocument/2006/relationships")) {
            s = axx.spr_u258B__u253B_/* $VF was: spr▋┻ */("link", "http://schemas.openxmlformats.org/officeDocument/2006/relationships");
         }
      }

      String s2;
      label43: {
         label42:
         if (s != null && s.length() > 0) {
            try {
               sprspga sprspga;
               sprspga sprspgax = sprspga = new sprspga(a.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u251A_/* $VF was: spr┚ */(s).spr_u2504__u21C7_/* $VF was: spr┄⇇ */());
               this.spr_u2122_ = sprspga.spr_u25A5__u2022__uFEFF__u2014_/* $VF was: spr▥•﻿— */();
               this.spr_u2021_ = sprazia.spr_u2579__u2326__uFEFF__u2014_/* $VF was: spr╹⌦﻿— */(sprspgax.spr_u2440__uFE3B__uFEFF__u2014_/* $VF was: spr⑀︻﻿— */());
            } catch (Exception exception) {
               spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception);
               this.spr_u2122_ = a.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u251A_/* $VF was: spr┚ */(s).spr_u2504__u21C7_/* $VF was: spr┄⇇ */();
               this.spr_u2021_ = sprazia.spr_u2579__u2326__uFEFF__u2014_/* $VF was: spr╹⌦﻿— */(this.spr_u2122_);
               if (this.spr_u2122_.equals(spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u001b%\u0002")) && this.spr_u2021_.equals(sprmpd.spr_u2156__u201C_/* $VF was: spr⅖“ */("jzhc"))) {
                  this.spr_u2122_ = a.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u251A_/* $VF was: spr┚ */(ax).spr_u2504__u21C7_/* $VF was: spr┄⇇ */();
                  this.spr_u2021_ = sprazia.spr_u2579__u2326__uFEFF__u2014_/* $VF was: spr╹⌦﻿— */(this.spr_u2122_);
               }
               break label42;
            }

            s2 = ax;
            break label43;
         }

         s2 = ax;
      }

      if (s2 != null && ax.length() > 0) {
         this.spr_u201D_ = this.getPresentation()
            .spr_u2547__u2154_/* $VF was: spr╇⅔ */()
            .spr_u250D__u2155_/* $VF was: spr┍⅕ */()
            .spr_u21A0__u3004_/* $VF was: spr↠〄 */(a.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u251A_/* $VF was: spr┚ */(ax).spr_u2504__u21C7_/* $VF was: spr┄⇇ */());
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void setPlayMode(VideoPlayMode videoplaymode) throws Exception {
      this.spr_u201C_ = videoplaymode;
      switch (sprqgca.spr_u2031_[this.spr_u201C_.ordinal()]) {
         case 1:
            return;
         case 2:
         case 3:
            Iterator iterator1;
            Iterator iterator2 = iterator1 = this.getSlide().getTimeline().getInteractiveSequences().iterator();

            while (iterator2.hasNext()) {
               AnimationEffectCollection animationeffectcollection3 = (AnimationEffectCollection)iterator1.next();
               iterator2 = iterator1;
               animationeffectcollection3.spr_u3004__u3020_/* $VF was: spr〄〠 */(this);
            }

            this.getSlide().getTimeline().getMainSequence().spr_u3004__u3020_/* $VF was: spr〄〠 */(this);

            label55: {
               try {
                  this.getSlide()
                     .getTimeline()
                     .getMainSequence()
                     .spr_u2593__u3020_/* $VF was: spr▓〠 */(this, AnimationEffectType.MEDIA_PLAY, AnimationEffectSubtype.NONE, AnimationTriggerType.AFTER_PREVIOUS);
               } catch (IllegalAccessException illegalaccessexception1) {
                  illegalaccessexception1.printStackTrace();
                  break label55;
               } catch (InvocationTargetException invocationtargetexception1) {
                  invocationtargetexception1.printStackTrace();
                  break label55;
               } catch (InstantiationException instantiationexception1) {
                  instantiationexception1.printStackTrace();
                  break label55;
               } catch (AppException appexception1) {
                  appexception1.printStackTrace();
                  break label55;
               }
            }

            AnimationEffectCollection animationeffectcollection2 = this.getSlide().getTimeline().getInteractiveSequences().add(this);

            try {
               animationeffectcollection2.spr_u2593__u3020_/* $VF was: spr▓〠 */(
                  this, AnimationEffectType.MEDIA_PAUSE, AnimationEffectSubtype.NONE, AnimationTriggerType.ON_PAGE_CLICK
               );
               return;
            } catch (IllegalAccessException illegalaccessexception) {
               illegalaccessexception.printStackTrace();
               return;
            } catch (InvocationTargetException invocationtargetexception) {
               invocationtargetexception.printStackTrace();
               return;
            } catch (InstantiationException instantiationexception) {
               instantiationexception.printStackTrace();
               return;
            } catch (AppException appexception) {
               appexception.printStackTrace();
               return;
            }
         case 4:
            Iterator a;
            Iterator iterator3 = a = this.getSlide().getTimeline().getInteractiveSequences().iterator();

            while (iterator3.hasNext()) {
               AnimationEffectCollection ax = (AnimationEffectCollection)a.next();
               iterator3 = a;
               ax.spr_u3004__u3020_/* $VF was: spr〄〠 */(this);
            }

            this.getSlide().getTimeline().getMainSequence().spr_u3004__u3020_/* $VF was: spr〄〠 */(this);
            AnimationEffectCollection ax = this.getSlide().getTimeline().getInteractiveSequences().add(this);

            try {
               ax.spr_u2593__u3020_/* $VF was: spr▓〠 */(this, AnimationEffectType.MEDIA_PAUSE, AnimationEffectSubtype.NONE, AnimationTriggerType.ON_PAGE_CLICK);
               return;
            } catch (IllegalAccessException illegalaccessexception2) {
               illegalaccessexception2.printStackTrace();
               return;
            } catch (InvocationTargetException invocationtargetexception2) {
               invocationtargetexception2.printStackTrace();
               return;
            } catch (InstantiationException instantiationexception2) {
               instantiationexception2.printStackTrace();
               return;
            } catch (AppException appexception2) {
               appexception2.printStackTrace();
            }
      }
   }

   @Override
   public AudioVolumeType getVolume() {
      return this.spr_u2022_;
   }

   @Override
   public VideoData getEmbeddedVideoData() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2508__u253F_/* $VF was: spr┈┿ */(sprgoca sprgoca, spragp spragp) throws Exception {
      super.spr_u2508__u253F_/* $VF was: spr┈┿ */(sprgoca, spragp);
      VideoPlayMode a = this.spr_u201C_;
      this.spr_u201C_ = VideoPlayMode.MIXED;
      this.setPlayMode(a);
   }

   @Override
   public void setEmbeddedVideoData(VideoData videodata) throws DocumentEditException {
      if (videodata != null && this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */() != videodata.spr_u201D_) {
         throw new DocumentEditException(
            spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "*/\u0007i\u001dn\b=\u001a'\u000e I\u0018\u0000*\f!I!\u000b$\f-\u001dn\u000f<\u0006#I:\u0001+I/\u0007!\u001d&\f<I>\u001b+\u001a+\u0007:\b:\u0000!\u0007`"
            )
         );
      }

      this.spr_u201D_ = videodata;
   }

   @Override
   public void setPlayLoopMode(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   @Override
   public void setVolume(AudioVolumeType audiovolumetype) {
      this.spr_u2022_ = audiovolumetype;
   }

   @Override
   public void setFullScreenMode(boolean i) {
      this.spr_u00AE_ = (boolean)i;
   }

   @Override
   public boolean getHideAtShowing() {
      return this.spr_u2026_;
   }

   @Override
   public String getLinkPathLong() {
      return this.spr_u2122_;
   }

   @Override
   public boolean getFullScreenMode() {
      return this.spr_u00AE_;
   }

   public sprzwba(ShapeCollection shapecollection, sprksaa sprksaa, sprgoca sprgoca) throws Exception {
      super(shapecollection, sprksaa, sprgoca);
      sprqka sprqka;
      int k;
      label43: {
         this.spr_u2122_ = "";
         this.spr_u2021_ = "";
         this.spr_u201D_ = null;
         this.spr_u2022_ = AudioVolumeType.MIXED;
         float[] afloat = new float[4];
         boolean flag = true;
         afloat[0] = 0.0F;
         afloat[1] = 0.2F;
         afloat[2] = 0.5F;
         afloat[3] = 0.8F;
         this.spr_u2046_ = afloat;
         int i = 0;
         sprqka = null;
         sprjoaa a;
         if (sprksaa != null
            && sprksaa.spr_u25CF__u258A_/* $VF was: spr●▊ */() != null
            && sprksaa.spr_u25CF__u258A_/* $VF was: spr●▊ */().spr_u21C6__u258B_/* $VF was: spr⇆▋ */() != null
            && (a = sprksaa.spr_u25CF__u258A_/* $VF was: spr●▊ */()) != null) {
            if (a.spr_u21C6__u258B_/* $VF was: spr⇆▋ */() != null) {
               int ax = (int)(sprksaa.spr_u25CF__u258A_/* $VF was: spr●▊ */().spr_u21C6__u258B_/* $VF was: spr⇆▋ */().spr_u2517__u21C6_/* $VF was: spr┗⇆ */() & 4294967295L);
               sprydz axx;
               if ((axx = sprgoca.spr_u00B6_.spr_u2031_.spr_u25D1__u2588_/* $VF was: spr◑█ */()) != null && (sprqka = axx.spr_u251B__u258F_/* $VF was: spr┛▏ */(ax)) != null) {
                  i = 1;
               }
            }

            sproxy sproxy = null;
            if (a.spr_u25D1__u2589_/* $VF was: spr◑▉ */() != null) {
               sproxy = a.spr_u25D1__u2589_/* $VF was: spr◑▉ */().spr_u2446__u2590_/* $VF was: spr⑆▐ */();
            }

            if (sproxy != null) {
               this.spr_u201C_ = (sproxy.spr_u2528__u21C7_/* $VF was: spr┨⇇ */() & 4294967295L & 4L) == 0L ? VideoPlayMode.ON_CLICK : VideoPlayMode.AUTO;
               k = i;
               break label43;
            }

            this.spr_u201C_ = VideoPlayMode.ON_CLICK;
         }

         k = i;
      }

      if (k == 0) {
         throw new sprftaa(sprmpd.spr_u2156__u201C_/* $VF was: spr⅖“ */("aK[\u0004NJ\u000frF@JK\u0001"));
      }

      sprnaz sprnaz = sprqka.spr_u233C__u00A7_/* $VF was: spr⌼§ */();
      this.setLinkPathLong(sprqka.spr_u215A__u2122_/* $VF was: spr⅚™ */().spr_u252F__u2590_/* $VF was: spr┯▐ */());
      this.spr_u2020_ = sprnaz.spr_u222F__u2590_/* $VF was: spr∯▐ */();
      this.setClick(ClickHyperlink.spr_u21C7__u2157_/* $VF was: spr⇇⅗ */());
      this.spr_u2022_ = AudioVolumeType.MEDIUM;
   }

   @Override
   public void setEmbedImage(IImageData iimagedata) throws DocumentEditException {
      this.getPictureFill().getPicture().setEmbedImage((sprrar)iimagedata);
   }

   @Override
   public void setRewindVideo(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   @Override
   public boolean getRewindVideo() {
      return this.spr_u2031_;
   }

   @Override
   public void setLinkPathLong(String s) throws Exception {
      if (s != null) {
         this.spr_u2122_ = s.replace(" ", spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("k[~"));
         this.spr_u2021_ = sprazia.spr_u2579__u2326__uFEFF__u2014_/* $VF was: spr╹⌦﻿— */(this.spr_u2122_);
      } else {
         this.spr_u2122_ = this.spr_u2021_ = null;
      }
   }
}
