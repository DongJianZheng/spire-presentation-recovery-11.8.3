package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class sprqkha extends ScheduledThreadPoolExecutor {
   private HashMap<sprzeha, sprziha> spr_u2031_ = new HashMap<>(1000);

   public sprseha spr_u2339__u21C6__uFEFF__u2014_/* $VF was: spr⌹⇆﻿— */(sprojha sprojha, spriiha spriiha, Object object, int i, boolean j) {
      return this.spr_u2516__u21C7__uFEFF__u2014_/* $VF was: spr┖⇇﻿— */(sprojha, spriiha, object, i, (boolean)j);
   }

   public sprseha spr_u2516__u21C7__uFEFF__u2014_/* $VF was: spr┖⇇﻿— */(sprojha sprojha, spriiha spriiha, Object object, long i, boolean j) {
      if (i < -1L) {
         throw new sprawja(
            spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u000f6\n3\u0015?\u00055\b>\u0015\u000e\u000f7\u0003\u0015\u0013./4\u0012?\u0014,\u00076"),
            sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("bqAfIv\fiYwX$Na\faEpDa^$BkB)BaKeXmZa\feB`\fhIw_$XlMj\fk^$IuYe@$Xk\fMBp\u001f6\u0002IM|ze@qI$Cv\f)\u001d*")
         );
      }

      sprzeha sprzeha = new sprzeha(spriiha, true, object);
      ScheduledFuture scheduledfuture;
      sprojha sprojhax;
      if (!j) {
         scheduledfuture = this.scheduleAtFixedRate(sprzeha, i, i, TimeUnit.MILLISECONDS);
         sprojhax = sprojha;
      } else {
         scheduledfuture = this.schedule(sprzeha, i, TimeUnit.MILLISECONDS);
         sprojhax = sprojha;
      }

      synchronized (sprojhax) {
         if (sprojha != null) {
            this.spr_u2541__u21C7__uFEFF__u2014_/* $VF was: spr╁⇇﻿— */(sprzeha, sprojha);
         }
      }

      sprseha sprseha = new sprseha();
      sprseha.spr_u201D__u21C7__uFEFF__u2014_/* $VF was: spr”⇇﻿— */(new sprrgja(sprvlca.spr_u2543__u2583_/* $VF was: spr╃▃ */(scheduledfuture)));
      sprseha.spr_u322C__u20DD__u21C7__uFEFF__u2014_/* $VF was: spr㈬⃝⇇﻿— */(sprojha);
      return sprseha;
   }

   public sprqkha(int i) {
      super(i);
   }

   @Override
   public void finalize() {
      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u2031_.values().iterator(); iterator1.hasNext(); iterator1 = iterator) {
         ((sprziha)iterator.next()).spr_u233E__u21C7__uFEFF__u2014_/* $VF was: spr⌾⇇﻿— */();
      }

      this.spr_u2031_.clear();
      super.finalize();
   }

   public sprseha spr_u21C6__u21C7__uFEFF__u2014_/* $VF was: spr⇆⇇﻿— */(sprojha sprojha, spriiha spriiha, Object object, sprfoha sprfoha, boolean i) {
      long j;
      if ((j = (long)sprfoha.spr_uFE3C__u21C6__uFEFF__u2014_/* $VF was: spr︼⇆﻿— */()) < -1L) {
         throw new sprawja(
            spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u000f7\u00035\u0013."),
            sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("bqAfIv\fiYwX$Na\faEpDa^$BkB)BaKeXmZa\feB`\fhIw_$XlMj\fk^$IuYe@$Xk\fMBp\u001f6\u0002IM|ze@qI$Cv\f)\u001d*")
         );
      } else if (j > 2147483647L) {
         throw new sprawja(
            spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u000f7\u00035\u0013."),
            sprzqh.spr_u2156__u201C_/* $VF was: spr⅖“ */("E^cYiIjX$Aq_p\ffI$@a_w\fpDeB$Cv\fa]qMh\fpC$\u001eZ\u001f5\f)\f5\fiEh@m_aOkB`_*")
         );
      } else {
         return this.spr_u2516__u21C7__uFEFF__u2014_/* $VF was: spr┖⇇﻿— */(sprojha, spriiha, object, j, (boolean)i);
      }
   }

   public static java.util.HashMap spr_u2594__u21C7__uFEFF__u2014_(com.spire.presentation.packages.sprqkha arg0) {
      java.util.HashMap recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   private void spr_u2541__u21C7__uFEFF__u2014_(com.spire.presentation.packages.sprzeha arg0, com.spire.presentation.packages.sprojha arg1) {
      com.spire.presentation.packages.sprhlha recoveredValue1 = new com.spire.presentation.packages.sprhlha((com.spire.presentation.packages.sprqkha)(this), (com.spire.presentation.packages.sprojha)(arg1), (com.spire.presentation.packages.sprzeha)(arg0));
      com.spire.presentation.packages.sprhlha recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprziha recoveredValue4 = new com.spire.presentation.packages.sprziha((com.spire.presentation.packages.spryup)(recoveredValue2));
      com.spire.presentation.packages.sprziha recoveredValue5 = recoveredValue4;
      ((com.spire.presentation.packages.sprziha)(recoveredValue5)).spr_u25D1__u2018_();
      java.util.HashMap recoveredValue6 = this.spr_u2031_;
      java.lang.Object recoveredValue7 = ((java.util.HashMap)(recoveredValue6)).put((java.lang.Object)(arg0), (java.lang.Object)(recoveredValue5));
      return;
   }
}
