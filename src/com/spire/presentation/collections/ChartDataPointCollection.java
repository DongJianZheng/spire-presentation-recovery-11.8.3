package com.spire.presentation.collections;

import com.spire.presentation.charts.entity.ChartDataPoint;
import com.spire.presentation.packages.sprfpz;
import com.spire.presentation.packages.sprjtba;
import com.spire.presentation.packages.sproq;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprwvn;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class ChartDataPointCollection implements sproq {
   private sprwvn spr_u2031_ = new sprwvn();

   public int add(ChartDataPoint chartdatapoint) {
      return chartdatapoint == null ? -1 : sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, chartdatapoint);
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   public int getCount() {
      return this.spr_u2031_.size();
   }

   public void spr_u250C__u3020_/* $VF was: spr┌〠 */(sprjtba sprjtba, sprfpz sprfpz) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((ChartDataPoint)a.next()).spr_u250C__u3020_/* $VF was: spr┌〠 */(sprjtba, sprfpz);
      }
   }

   public ChartDataPoint get(int i) {
      return (ChartDataPoint)this.spr_u2031_.get(i);
   }

   public void spr_u257E__u3020_/* $VF was: spr╾〠 */(sprjtba sprjtba, sprfpz sprfpz) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      Iterator a;
      for (Iterator iterator1 = a = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = a) {
         ((ChartDataPoint)a.next()).spr_u257E__u3020_/* $VF was: spr╾〠 */(sprjtba, sprfpz);
      }
   }
}
