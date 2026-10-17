package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import java.lang.reflect.InvocationTargetException;

public class sprxjr extends sprngr {
   @Override
   public boolean removeNodeByPosition(int i) {
      try {
         return super.removeNodeByPosition(i);
      } catch (IllegalAccessException illegalaccessexception) {
         illegalaccessexception.printStackTrace();
      } catch (sprpvaa sprpvaa) {
         sprpvaa.printStackTrace();
      } catch (DocumentEditException documenteditexception) {
         documenteditexception.printStackTrace();
      } catch (InstantiationException instantiationexception) {
         instantiationexception.printStackTrace();
      } catch (InvocationTargetException invocationtargetexception) {
         invocationtargetexception.printStackTrace();
      } catch (sprecr sprecr) {
         sprecr.printStackTrace();
      }

      return false;
   }

   public sprtrr spr_u2512__u253F_/* $VF was: spr┒┿ */() {
      try {
         return (sprtrr)super.addNode();
      } catch (IllegalAccessException illegalaccessexception) {
         illegalaccessexception.printStackTrace();
      } catch (InvocationTargetException invocationtargetexception) {
         invocationtargetexception.printStackTrace();
      } catch (InstantiationException instantiationexception) {
         instantiationexception.printStackTrace();
      } catch (sprpvaa sprpvaa) {
         sprpvaa.printStackTrace();
      } catch (DocumentEditException documenteditexception) {
         documenteditexception.printStackTrace();
      } catch (sprecr sprecr) {
         sprecr.printStackTrace();
      }

      return null;
   }

   public sprxjr(sprtrr sprtrr) {
      super(sprtrr);
   }

   public sprtrr spr_u2109__u253E_/* $VF was: spr℉┾ */(int i) {
      return (sprtrr)super.getNodeByPosition(i);
   }

   public sprtrr spr_u253D__u253F_/* $VF was: spr┽┿ */(int i) {
      try {
         return (sprtrr)super.addNodeByPosition(i);
      } catch (IllegalAccessException illegalaccessexception) {
         illegalaccessexception.printStackTrace();
      } catch (InstantiationException instantiationexception) {
         instantiationexception.printStackTrace();
      } catch (InvocationTargetException invocationtargetexception) {
         invocationtargetexception.printStackTrace();
      } catch (sprecr sprecr) {
         sprecr.printStackTrace();
      } catch (sprpvaa sprpvaa) {
         sprpvaa.printStackTrace();
      } catch (DocumentEditException documenteditexception) {
         documenteditexception.printStackTrace();
      }

      return null;
   }

   public sprtrr spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprtrr)this.spr_u2031_.get(i);
   }

   public com.spire.presentation.diagrams.ISmartArtNode addNodeByPosition(int arg0) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException, com.spire.presentation.packages.sprecr, com.spire.presentation.packages.sprpvaa, com.spire.presentation.DocumentEditException {
      com.spire.presentation.packages.sprtrr recoveredValue0 = ((com.spire.presentation.packages.sprxjr)(this)).spr_u253D__u253F_((int)(arg0));
      return (com.spire.presentation.diagrams.ISmartArtNode)(recoveredValue0);
   }

   public com.spire.presentation.diagrams.ISmartArtNode addNode() throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException, java.lang.InstantiationException, com.spire.presentation.packages.sprpvaa, com.spire.presentation.DocumentEditException, com.spire.presentation.packages.sprecr {
      com.spire.presentation.packages.sprtrr recoveredValue0 = ((com.spire.presentation.packages.sprxjr)(this)).spr_u2512__u253F_();
      return (com.spire.presentation.diagrams.ISmartArtNode)(recoveredValue0);
   }

   public com.spire.presentation.diagrams.ISmartArtNode getNodeByPosition(int arg0) {
      com.spire.presentation.packages.sprtrr recoveredValue0 = ((com.spire.presentation.packages.sprxjr)(this)).spr_u2109__u253E_((int)(arg0));
      return (com.spire.presentation.diagrams.ISmartArtNode)(recoveredValue0);
   }

   public com.spire.presentation.diagrams.ISmartArtNode get(int arg0) {
      com.spire.presentation.packages.sprtrr recoveredValue0 = ((com.spire.presentation.packages.sprxjr)(this)).spr_u2534_((int)(arg0));
      return (com.spire.presentation.diagrams.ISmartArtNode)(recoveredValue0);
   }

}
