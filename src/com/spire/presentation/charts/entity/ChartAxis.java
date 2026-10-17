package com.spire.presentation.charts.entity;

import com.spire.presentation.ISlideComponent;
import com.spire.presentation.packages.sprerba;
import com.spire.presentation.packages.sprgcca;
import com.spire.presentation.packages.sprhsba;
import com.spire.presentation.packages.sprkdca;
import com.spire.presentation.packages.sprlgca;
import com.spire.presentation.packages.sprmhca;
import com.spire.presentation.packages.sprorba;
import com.spire.presentation.packages.sprqoba;
import com.spire.presentation.packages.sprzmba;
import com.spire.presentation.packages.sprzoba;

import java.util.Iterator;

import com.spire.presentation.AppException;
import com.spire.presentation.DocumentEditException;
import com.spire.presentation.ITextFrameProperties;
import com.spire.presentation.ParagraphEx;
import com.spire.presentation.PptObject;
import com.spire.presentation.TextLineFormat;
import com.spire.presentation.TriState;
import com.spire.presentation.charts.AxisPositionType;
import com.spire.presentation.charts.AxisType;
import com.spire.presentation.charts.ChartBaseUnitType;
import com.spire.presentation.charts.ChartCrossesType;
import com.spire.presentation.charts.ChartDisplayUnitType;
import com.spire.presentation.charts.CrossBetweenType;
import com.spire.presentation.charts.IChartGridLine;
import com.spire.presentation.charts.TickLabelPositionType;
import com.spire.presentation.charts.TickMarkType;
import com.spire.presentation.packages.spravba;
import com.spire.presentation.packages.sprebca;
import com.spire.presentation.packages.sprixba;
import com.spire.presentation.packages.sprlyx;
import com.spire.presentation.packages.sprlzba;
import com.spire.presentation.packages.sprmqba;
import com.spire.presentation.packages.sprnxba;
import com.spire.presentation.packages.sprpcca;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprqzba;
import com.spire.presentation.packages.spruhj;
import com.spire.presentation.packages.sprunba;
import com.spire.presentation.packages.sprvyba;
import com.spire.presentation.packages.sprwnba;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprxbca;
import com.spire.presentation.packages.sprytba;
import com.spire.presentation.packages.sprzaca;
import java.lang.reflect.InvocationTargetException;

public class ChartAxis extends PptObject implements IChartAxis {
   private boolean spr_u244A_ = false;
   public boolean spr_u222F_;
   private sprzaca spr_u2242_;
   private boolean spr_u21C7_;
   private boolean spr_u21AE_;
   public int spr_u2247_;
   private ChartTextArea spr_u222D_;
   private float spr_u21A1_;
   private sprxbca spr_u2328_;
   public boolean spr_u232E_;
   public double spr_u222B_;
   private ChartBaseUnitType spr_u21C6_;
   private boolean spr_u06E9_;
   private boolean spr_u233A_;
   private TextLineFormat spr_u222C_;
   private AxisPositionType spr_u2326_;
   public boolean spr_u2243_;
   private TextLineFormat spr_u2327_;
   private int spr_u232B_;
   private boolean spr_u2339_;
   public sprpcca spr_u21A0_;
   private ChartEffectFormat spr_u233B_;
   private boolean spr_u224C_;
   private TickLabelPositionType spr_u232D_;
   private ChartBaseUnitType spr_u222E_;
   private float spr_u232C_;
   private TextLineFormat spr_u224B_;
   private sprebca spr_uFE34_;
   private int spr_u2042_;
   public sprixba spr_u2030_;
   private int spr_uFE3C_;
   private long spr_u2023_;
   private boolean spr_u2013_;
   private sprunba spr_uFEFF__u2014_;
   public sprlzba spr_u00AC_;
   private ChartBaseUnitType spr_uFE3B_;
   private float spr_u203B_;
   public boolean spr_u00A7_;
   public TriState spr_u2046_;
   private boolean spr_u2122_;
   private boolean spr_u2021_;
   private ChartCrossesType spr_u2022_;
   private boolean spr_u00AE_;
   private float spr_u00A9_;
   private TickMarkType spr_u2019_;
   private boolean spr_u00B6_;
   private int spr_u201C_;
   private boolean spr_u2018_;
   private String spr_u2020_;
   private boolean spr_u2026_;
   private ChartDisplayUnitType spr_u203C_ = ChartDisplayUnitType.NONE;
   public double spr_u201D_;
   private TickMarkType spr_u2031_;

   @Override
   public void isHasAutomaticBins(boolean i) {
      this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u322D__u20DF__u3020_/* $VF was: spr㈭⃟〠 */((boolean)i);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public ChartAxis(sprebca sprebca) {
      this.spr_u21C7_ = true;
      this.spr_u2339_ = true;
      this.spr_u2122_ = true;
      this.spr_u224C_ = true;
      this.spr_u2026_ = false;
      this.spr_u2042_ = 10;
      this.spr_u2013_ = false;
      this.spr_u2046_ = TriState.TRUE;
      this.spr_u2031_ = TickMarkType.TICK_MARK_NONE;
      this.spr_u2019_ = TickMarkType.TICK_MARK_NONE;
      this.spr_u232D_ = TickLabelPositionType.TICK_LABEL_POSITION_NEXT_TO_AXIS;
      this.spr_u222C_ = new TextLineFormat(null);
      this.spr_u224B_ = new TextLineFormat(null);
      this.spr_u2327_ = new TextLineFormat(null);
      this.spr_u2022_ = ChartCrossesType.AXIS_CROSSES_AT_ZERO;
      this.spr_u2023_ = 1L;
      this.spr_u2018_ = true;
      this.spr_u2020_ = "";
      this.spr_u2243_ = true;
      this.spr_u2247_ = -1;
      this.spr_u2021_ = false;
      this.spr_u233A_ = false;
      this.spr_u21AE_ = false;
      this.spr_u2242_ = sprzaca.spr_u2026_;
      this.spr_u232E_ = true;
      this.spr_u232B_ = 1;
      this.spr_u00B6_ = true;
      this.spr_u232C_ = -1.0F;
      this.spr_u00AE_ = false;
      this.spr_uFE34_ = sprebca;
      this.spr_uFE3C_ = this.spr_u00A9__u3027_/* $VF was: spr©〧 */();
      this.spr_u2328_ = new sprxbca(this.spr_uFE34_);

      ChartAxis chartaxis1;
      label25: {
         try {
            this.getTextProperties().getParagraphs().append(new ParagraphEx());
         } catch (DocumentEditException documenteditexception) {
            chartaxis1 = this;
            documenteditexception.printStackTrace();
            break label25;
         } catch (Exception exception2) {
            exception2.printStackTrace();

            try {
               chartaxis1 = this;
               break label25;
            } catch (Exception exception1) {
               exception1.printStackTrace();
               return;
            }
         }

         chartaxis1 = this;
      }

      try {
         chartaxis1.spr_u233B_ = new ChartEffectFormat();
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   @Override
   public boolean isAutoMinor() {
      return this.spr_u2122_;
   }

   public int getLblOffset() {
      return this.spr_u2247_ >= 0 ? this.spr_u2247_ : 100;
   }

   @Override
   public void setMajorTickMark(TickMarkType tickmarktype) {
      this.spr_u2031_ = tickmarktype;
   }

   @Override
   public float getMinorUnit() {
      return this.spr_u203B_;
   }

   @Override
   public void setTextRotationAngle(float f) {
      this.spr_u2328_.spr_u2021_ = f;
   }

   @Override
   public void setMaxValue(float f) {
      this.spr_u201D_ = f;
   }

   @Override
   public float getMaxValue() {
      return (float)this.spr_u201D_;
   }

   @Override
   public int getLogScale() {
      return this.spr_u2042_;
   }

   @Override
   public void setMinValue(float f) {
      this.spr_u222B_ = f;
   }

   @Override
   public void isAutomaticTickMarkSpacing(boolean i) {
      this.spr_u00B6_ = (boolean)i;
   }

   @Override
   public void setCrossAt(float f) {
      this.spr_u00A9_ = f;
   }

   @Override
   public void setPosition(AxisPositionType axispositiontype) {
      this.spr_u2326_ = axispositiontype;
   }

   @Override
   public void setLogScale(int i) {
      this.spr_u2042_ = i;
   }

   public void spr_uFE34__u3027_(int i) {
      this.spr_u201C_ = i;
   }

   public ChartAxis(sprqzba sprqzba, sprebca sprebca) {
      this.spr_u21C7_ = true;
      this.spr_u2339_ = true;
      this.spr_u2122_ = true;
      this.spr_u224C_ = true;
      this.spr_u2026_ = false;
      this.spr_u2042_ = 10;
      this.spr_u2013_ = false;
      this.spr_u2046_ = TriState.TRUE;
      this.spr_u2031_ = TickMarkType.TICK_MARK_NONE;
      this.spr_u2019_ = TickMarkType.TICK_MARK_NONE;
      this.spr_u232D_ = TickLabelPositionType.TICK_LABEL_POSITION_NEXT_TO_AXIS;
      this.spr_u222C_ = new TextLineFormat(null);
      this.spr_u224B_ = new TextLineFormat(null);
      this.spr_u2327_ = new TextLineFormat(null);
      this.spr_u2022_ = ChartCrossesType.AXIS_CROSSES_AT_ZERO;
      this.spr_u2023_ = 1L;
      this.spr_u2018_ = true;
      this.spr_u2020_ = "";
      this.spr_u2243_ = true;
      this.spr_u2247_ = -1;
      this.spr_u2021_ = false;
      this.spr_u233A_ = false;
      this.spr_u21AE_ = false;
      this.spr_u2242_ = sprzaca.spr_u2026_;
      this.spr_u232E_ = true;
      this.spr_u232B_ = 1;
      this.spr_u00B6_ = true;
      this.spr_u232C_ = -1.0F;
      this.spr_u00AE_ = false;
      this.spr_uFE34_ = sprebca;
      this.spr_u233A_ = true;
      this.spr_u257F__u3020_/* $VF was: spr╿〠 */(sprqzba, sprebca);
      if (sprqzba.spr_u201D_ != null) {
         this.spr_u2339_ = sprqzba.spr_u201D_.spr_u201D_ == 0.0F;
         if (!this.spr_u2339_) {
            this.spr_u21A1_ = sprqzba.spr_u201D_.spr_u201D_;
         }
      }

      sprqzba sprqzbax;
      if (sprqzba.spr_u2019_ != null) {
         sprqzbax = sprqzba;
         this.spr_u21C6_ = sprqzba.spr_u2019_.spr_u201D_;
      } else {
         this.spr_u222E_ = ChartBaseUnitType.DAYS;
         sprqzbax = sprqzba;
      }

      if (sprqzbax.spr_u2019_ != null) {
         this.spr_u222E_ = sprqzba.spr_u2019_.spr_u201D_;
         sprqzbax = sprqzba;
      } else {
         this.spr_u222E_ = ChartBaseUnitType.DAYS;
         sprqzbax = sprqzba;
      }

      if (sprqzbax.spr_u203C_ != null) {
         this.spr_uFE3B_ = sprqzba.spr_u203C_.spr_u203C_;
         sprqzbax = sprqzba;
      } else {
         this.spr_uFE3B_ = ChartBaseUnitType.DAYS;
         sprqzbax = sprqzba;
      }

      if (sprqzbax.spr_u201C_ != null) {
         this.spr_u232E_ = sprqzba.spr_u201C_.spr_u2031_;
      }
   }

   @Override
   public ChartTextArea getTitle() {
      return this.spr_u222D_;
   }

   @Override
   public void isAutoMax(boolean i) {
      this.spr_u21C7_ = (boolean)i;
   }

   @Override
   public void setTickMarkSpacing(int i) throws AppException {
      if (i <= 0) {
         throw new AppException(
            spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\b,\u00076\u000f>F,\u00076\u0013?\\z\u000b/\u0015.F8\u0003z\u0001(\u0003;\u0012?\u0014z\u00122\u00074Fj")
         );
      }

      this.spr_u232B_ = i;
      this.spr_u00B6_ = false;
   }

   @Override
   public void isCrossCategories(boolean i) {
      this.spr_u06E9_ = (boolean)i;
   }

   @Override
   public long getTickLabelSpacing() {
      return this.spr_u2023_;
   }

   @Override
   public AxisType getAxisType() {
      if (this.spr_u2242_ == sprzaca.spr_u2026_) {
         if (this.spr_u233A_) {
            return AxisType.DateAxis;
         } else {
            return this.spr_u232E_ ? AxisType.Auto : AxisType.TextAxis;
         }
      } else if (this.spr_u2242_ == sprzaca.spr_u2018_) {
         return AxisType.DateAxis;
      } else {
         return this.spr_u2242_ != sprzaca.spr_u201C_ && this.spr_u2242_ != sprzaca.spr_u201D_ ? AxisType.Auto : AxisType.TextAxis;
      }
   }

   @Override
   public void setDisplayUnit(ChartDisplayUnitType chartdisplayunittype) {
      this.spr_u203C_ = chartdisplayunittype;
   }

   @Override
   public void setAxisType(AxisType axistype) {
      if (this.spr_u233A_) {
         if (axistype == AxisType.Auto) {
            this.spr_u2242_ = sprzaca.spr_u2031_;
            this.spr_u232E_ = true;
            this.spr_u222F_ = false;
            return;
         }

         if (axistype == AxisType.TextAxis) {
            this.spr_u2242_ = sprzaca.spr_u201D_;
            this.spr_u232E_ = false;
            this.spr_u222F_ = false;
            return;
         }
      } else {
         if (axistype == AxisType.DateAxis) {
            if (this.spr_uFE34_.spr_u2046_ == null) {
               this.spr_uFE34_.spr_u2046_ = new sprnxba();
               this.spr_uFE34_.spr_u2046_.spr_u2031_ = false;
            }

            this.spr_u2242_ = sprzaca.spr_u2018_;
            this.spr_u232E_ = false;
            this.spr_u222F_ = true;
            return;
         }

         if (axistype == AxisType.Auto && !this.spr_u232E_) {
            this.spr_u2242_ = sprzaca.spr_u203C_;
            this.spr_u232E_ = true;
            return;
         }

         if (this.spr_u232E_ && axistype == AxisType.TextAxis) {
            this.spr_u2242_ = sprzaca.spr_u201C_;
            this.spr_u232E_ = false;
            return;
         }

         this.spr_u2242_ = sprzaca.spr_u2026_;
      }
   }

   @Override
   public boolean isAutomaticTickLabelSpacing() {
      return this.spr_u2018_;
   }

   @Override
   public void setMajorUnitScale(ChartBaseUnitType chartbaseunittype) {
      this.spr_u21C6_ = chartbaseunittype;
   }

   @Override
   public float getMajorUnit() {
      return this.spr_u21A1_;
   }

   @Override
   public void hasTitle(boolean i) {
      ChartAxis chartaxis1;
      label20: {
         label19:
         if ((this.spr_u21AE_ = (boolean)i) && this.spr_u222D_ == null) {
            try {
               this.spr_u222D_ = new ChartTextArea(null, this.spr_uFE34_);
            } catch (Exception exception) {
               exception.printStackTrace();
               break label19;
            }

            chartaxis1 = this;
            break label20;
         }

         chartaxis1 = this;
      }

      chartaxis1.spr_u21AE_ = (boolean)i;
   }

   @Override
   public void setMinorUnit(float f) {
      this.spr_u203B_ = f;
   }

   @Override
   public void hasDataSource(boolean i) {
      this.spr_u2243_ = (boolean)i;
   }

   @Override
   public boolean isAutoMax() {
      return this.spr_u21C7_;
   }

   @Override
   public IChartGridLine getMajorGridTextLines() {
      return this.spr_u2327_;
   }

   @Override
   public void isAutoMajor(boolean i) {
      this.spr_u2339_ = (boolean)i;
   }

   @Override
   public void setBaseUnitScale(ChartBaseUnitType chartbaseunittype) {
      this.spr_uFE3B_ = chartbaseunittype;
   }

   @Override
   public int getLabelsDistance() {
      return this.getLblOffset();
   }

   @Override
   public boolean hasMultiLvlLbl() {
      return this.spr_uFEFF__u2014_ != null ? !this.spr_uFEFF__u2014_.spr_u201D_ : false;
   }

   @Override
   public void isAutoMin(boolean i) {
      this.spr_u224C_ = (boolean)i;
   }

   @Override
   public TickMarkType getMajorTickMark() {
      return this.spr_u2031_;
   }

   @Override
   public ChartCrossesType getChartCrossType() {
      return this.spr_u2022_;
   }

   @Override
   public void setMinorTickMark(TickMarkType tickmarktype) {
      this.spr_u2019_ = tickmarktype;
   }

   public ChartAxis(spravba spravba, sprebca sprebca) {
      this.spr_u21C7_ = true;
      this.spr_u2339_ = true;
      this.spr_u2122_ = true;
      this.spr_u224C_ = true;
      this.spr_u2026_ = false;
      this.spr_u2042_ = 10;
      this.spr_u2013_ = false;
      this.spr_u2046_ = TriState.TRUE;
      this.spr_u2031_ = TickMarkType.TICK_MARK_NONE;
      this.spr_u2019_ = TickMarkType.TICK_MARK_NONE;
      this.spr_u232D_ = TickLabelPositionType.TICK_LABEL_POSITION_NEXT_TO_AXIS;
      this.spr_u222C_ = new TextLineFormat(null);
      this.spr_u224B_ = new TextLineFormat(null);
      this.spr_u2327_ = new TextLineFormat(null);
      this.spr_u2022_ = ChartCrossesType.AXIS_CROSSES_AT_ZERO;
      this.spr_u2023_ = 1L;
      this.spr_u2018_ = true;
      this.spr_u2020_ = "";
      this.spr_u2243_ = true;
      this.spr_u2247_ = -1;
      this.spr_u2021_ = false;
      this.spr_u233A_ = false;
      this.spr_u21AE_ = false;
      this.spr_u2242_ = sprzaca.spr_u2026_;
      this.spr_u232E_ = true;
      this.spr_u232B_ = 1;
      this.spr_u00B6_ = true;
      this.spr_u232C_ = -1.0F;
      this.spr_u00AE_ = false;
      this.spr_uFE34_ = sprebca;
      if (spravba.spr_u201D_ != null) {
         this.spr_u2023_ = spravba.spr_u201D_.spr_u201D_;
         this.spr_u2018_ = false;
      }

      this.spr_u257F__u3020_/* $VF was: spr╿〠 */(spravba, sprebca);
   }

   @Override
   public void setMinorUnitScale(ChartBaseUnitType chartbaseunittype) {
      this.spr_u222E_ = chartbaseunittype;
   }

   @Override
   public void setCrossBetweenType(int i) {
      if (this.spr_u00AC_ != null) {
         this.spr_u00AC_.spr_u203C_ = i;
      }
   }

   @Override
   public void setChartCrossType(ChartCrossesType chartcrossestype) {
      this.spr_u2022_ = chartcrossestype;
   }

   @Override
   public void setOverflowBinValue(double d0) {
      this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_uFE3C__u3027_/* $VF was: spr︼〧 */(d0);
   }

   @Override
   public float getMinValue() {
      return (float)this.spr_u222B_;
   }

   @Override
   public void setNumberFormat(String s) {
      this.spr_u2020_ = s;
      if ("General".equals(s)) {
         this.spr_u2243_ = true;
      } else {
         this.spr_u2243_ = false;
      }
   }

   @Override
   public String getNumberFormat() {
      return this.spr_u2020_;
   }

   @Override
   public void isLogScale(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   @Override
   public void isBinningByCategory(boolean i) {
      this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u2525__u3020_/* $VF was: spr┥〠 */((boolean)i);
   }

   @Override
   public boolean isCrossCategories() {
      return this.spr_u06E9_;
   }

   @Override
   public void setTickLabelPosition(TickLabelPositionType ticklabelpositiontype) {
      this.spr_u232D_ = ticklabelpositiontype;
   }

   @Override
   public boolean isAutomaticTickMarkSpacing() {
      return this.spr_u00B6_;
   }

   public ChartAxis(sprytba sprytba, sprebca sprebca) {
      this.spr_u21C7_ = true;
      this.spr_u2339_ = true;
      this.spr_u2122_ = true;
      this.spr_u224C_ = true;
      this.spr_u2026_ = false;
      this.spr_u2042_ = 10;
      this.spr_u2013_ = false;
      this.spr_u2046_ = TriState.TRUE;
      this.spr_u2031_ = TickMarkType.TICK_MARK_NONE;
      this.spr_u2019_ = TickMarkType.TICK_MARK_NONE;
      this.spr_u232D_ = TickLabelPositionType.TICK_LABEL_POSITION_NEXT_TO_AXIS;
      this.spr_u222C_ = new TextLineFormat(null);
      this.spr_u224B_ = new TextLineFormat(null);
      this.spr_u2327_ = new TextLineFormat(null);
      this.spr_u2022_ = ChartCrossesType.AXIS_CROSSES_AT_ZERO;
      this.spr_u2023_ = 1L;
      this.spr_u2018_ = true;
      this.spr_u2020_ = "";
      this.spr_u2243_ = true;
      this.spr_u2247_ = -1;
      this.spr_u2021_ = false;
      this.spr_u233A_ = false;
      this.spr_u21AE_ = false;
      this.spr_u2242_ = sprzaca.spr_u2026_;
      this.spr_u232E_ = true;
      this.spr_u232B_ = 1;
      this.spr_u00B6_ = true;
      this.spr_u232C_ = -1.0F;
      this.spr_u00AE_ = false;
      this.spr_uFE34_ = sprebca;
      this.spr_u257F__u3020_/* $VF was: spr╿〠 */(sprytba, sprebca);
      if (sprytba.spr_u2018_ != null) {
         if (sprytba.spr_u2018_.spr_u2018_ != null) {
            this.spr_u203C_ = sprytba.spr_u2018_.spr_u2018_.spr_u201D_;
         }

         if (sprytba.spr_u2018_.spr_u201C_ != null) {
            this.spr_u2030_ = sprytba.spr_u2018_.spr_u201C_;
         }
      }

      if (sprytba.spr_u203C_ != null) {
         this.spr_u2339_ = sprytba.spr_u203C_.spr_u201D_ == 0.0F;
         if (!this.spr_u2339_) {
            this.spr_u21A1_ = sprytba.spr_u203C_.spr_u201D_;
         }
      }

      if (sprytba.spr_u2031_ != null) {
         this.spr_u2122_ = sprytba.spr_u2031_.spr_u201D_ == 0.0F;
         if (!this.spr_u2122_) {
            this.spr_u203B_ = sprytba.spr_u2031_.spr_u201D_;
         }
      }

      if (sprytba.spr_u2026_ != null) {
         this.spr_u00AC_ = sprytba.spr_u2026_;
      }

      if (sprytba.spr_u2026_ != null) {
         this.spr_u00AE_ = true;
      }

      if (sprytba.spr_u201C_ != null && sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("&l$j3g\"h1l").equals(sprytba.spr_u201C_)) {
         this.spr_u203C_ = ChartDisplayUnitType.PERCENTAGE;
      }
   }

   public sprpcca spr_u2023__u3027_/* $VF was: spr‣〧 */() {
      if (this.spr_u21A0_ == null) {
         this.spr_u21A0_ = new sprpcca();
      }

      return this.spr_u21A0_;
   }

   public void spr_u251E__u3027_/* $VF was: spr┞〧 */(TextLineFormat textlineformat) {
      this.spr_u222C_ = textlineformat;
   }

   @Override
   public int getTickMarkSpacing() {
      return this.spr_u232B_;
   }

   public void spr_u25A0__u3020_/* $VF was: spr■〠 */(ChartCrossesType chartcrossestype) {
      this.spr_u2022_ = chartcrossestype;
   }

   @Override
   public int getCrossBetweenType() {
      return this.spr_u00AC_ != null ? this.spr_u00AC_.spr_u203C_ : CrossBetweenType.NONE.getValue();
   }

   @Override
   public ChartDisplayUnitType getDisplayUnit() {
      return this.spr_u203C_;
   }

   @Override
   public void setLabelsDistance(int i) {
      this.spr_u2247_ = i;
   }

   @Override
   public boolean isHasAutomaticBins() {
      return this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u2503__u3020_/* $VF was: spr┃〠 */();
   }

   public ChartAxis(sprwnba sprwnba, sprebca sprebca) {
      this.spr_u21C7_ = true;
      this.spr_u2339_ = true;
      this.spr_u2122_ = true;
      this.spr_u224C_ = true;
      this.spr_u2026_ = false;
      this.spr_u2042_ = 10;
      this.spr_u2013_ = false;
      this.spr_u2046_ = TriState.TRUE;
      this.spr_u2031_ = TickMarkType.TICK_MARK_NONE;
      this.spr_u2019_ = TickMarkType.TICK_MARK_NONE;
      this.spr_u232D_ = TickLabelPositionType.TICK_LABEL_POSITION_NEXT_TO_AXIS;
      this.spr_u222C_ = new TextLineFormat(null);
      this.spr_u224B_ = new TextLineFormat(null);
      this.spr_u2327_ = new TextLineFormat(null);
      this.spr_u2022_ = ChartCrossesType.AXIS_CROSSES_AT_ZERO;
      this.spr_u2023_ = 1L;
      this.spr_u2018_ = true;
      this.spr_u2020_ = "";
      this.spr_u2243_ = true;
      this.spr_u2247_ = -1;
      this.spr_u2021_ = false;
      this.spr_u233A_ = false;
      this.spr_u21AE_ = false;
      this.spr_u2242_ = sprzaca.spr_u2026_;
      this.spr_u232E_ = true;
      this.spr_u232B_ = 1;
      this.spr_u00B6_ = true;
      this.spr_u232C_ = -1.0F;
      this.spr_u00AE_ = false;
      this.spr_uFE34_ = sprebca;
      if (sprwnba.spr_u2031_ != null) {
         this.spr_u2023_ = sprwnba.spr_u2031_.spr_u201D_;
         this.spr_u2018_ = false;
      }

      if (sprwnba.spr_u201C_ != null) {
         this.spr_u232B_ = sprwnba.spr_u201C_.spr_u201D_;
         this.spr_u00B6_ = false;
      }

      if (sprwnba.spr_u2026_ != null) {
         this.spr_u2247_ = sprwnba.spr_u2026_.spr_u201D_;
      }

      if (sprwnba instanceof sprwnba) {
         this.spr_uFEFF__u2014_ = sprwnba.spr_u2018_;
      }

      this.spr_u257F__u3020_/* $VF was: spr╿〠 */(sprwnba, sprebca);
      if (sprwnba.spr_u203C_ != null) {
         this.spr_u232E_ = sprwnba.spr_u203C_.spr_u2031_;
      }

      if (sprwnba.spr_u2022_ != null && sprwnba.spr_u2022_.spr_u201D_ == ChartCrossesType.CUSTOM && sprwnba.spr_u203B_ == null) {
         this.spr_u00A9_ = Float.NaN;
      }
   }

   @Override
   public boolean isMergeSameLabel() {
      return this.spr_u244A_;
   }

   @Override
   public double getUnderflowBinValue() {
      return this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u2589__u3020_/* $VF was: spr▉〠 */();
   }

   @Override
   public TickLabelPositionType getTickLabelPosition() {
      return this.spr_u232D_;
   }

   @Override
   public boolean isBinningByCategory() {
      return this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u2122__u3004_/* $VF was: spr™〄 */();
   }

   @Override
   public IChartGridLine getMinorGridLines() {
      return this.spr_u224B_;
   }

   @Override
   public void isReversed(boolean i) {
      this.spr_u2013_ = (boolean)i;
   }

   @Override
   public boolean isAutoMajor() {
      return this.spr_u2339_;
   }

   @Override
   public ChartBaseUnitType getMajorUnitScale() {
      if (this.spr_u21C6_ == null) {
         this.spr_u21C6_ = ChartBaseUnitType.DAYS;
      }

      return this.spr_u21C6_;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public ChartAxis() {
      this.spr_u21C7_ = true;
      this.spr_u2339_ = true;
      this.spr_u2122_ = true;
      this.spr_u224C_ = true;
      this.spr_u2026_ = false;
      this.spr_u2042_ = 10;
      this.spr_u2013_ = false;
      this.spr_u2046_ = TriState.TRUE;
      this.spr_u2031_ = TickMarkType.TICK_MARK_NONE;
      this.spr_u2019_ = TickMarkType.TICK_MARK_NONE;
      this.spr_u232D_ = TickLabelPositionType.TICK_LABEL_POSITION_NEXT_TO_AXIS;
      this.spr_u222C_ = new TextLineFormat(null);
      this.spr_u224B_ = new TextLineFormat(null);
      this.spr_u2327_ = new TextLineFormat(null);
      this.spr_u2022_ = ChartCrossesType.AXIS_CROSSES_AT_ZERO;
      this.spr_u2023_ = 1L;
      this.spr_u2018_ = true;
      this.spr_u2020_ = "";
      this.spr_u2243_ = true;
      this.spr_u2247_ = -1;
      this.spr_u2021_ = false;
      this.spr_u233A_ = false;
      this.spr_u21AE_ = false;
      this.spr_u2242_ = sprzaca.spr_u2026_;
      this.spr_u232E_ = true;
      this.spr_u232B_ = 1;
      this.spr_u00B6_ = true;
      this.spr_u232C_ = -1.0F;
      this.spr_u00AE_ = false;
      this.spr_uFE3C_ = this.spr_u00A9__u3027_/* $VF was: spr©〧 */();
      this.spr_u2328_ = new sprxbca(this.spr_uFE34_);

      ChartAxis chartaxis1;
      label25: {
         try {
            this.getTextProperties().getParagraphs().append(new ParagraphEx());
         } catch (DocumentEditException documenteditexception) {
            chartaxis1 = this;
            documenteditexception.printStackTrace();
            break label25;
         } catch (Exception exception2) {
            exception2.printStackTrace();

            try {
               chartaxis1 = this;
               break label25;
            } catch (Exception exception1) {
               exception1.printStackTrace();
               return;
            }
         }

         chartaxis1 = this;
      }

      try {
         chartaxis1.spr_u233B_ = new ChartEffectFormat();
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   @Override
   public void isAutoMinor(boolean i) {
      this.spr_u2122_ = (boolean)i;
   }

   @Override
   public ChartBaseUnitType getMinorUnitScale() {
      return this.spr_u222E_;
   }

   @Override
   public void isAutomaticTickLabelSpacing(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   @Override
   public ITextFrameProperties getTextProperties() {
      return this.spr_u2328_;
   }

   @Override
   public TickMarkType getMinorTickMark() {
      return this.spr_u2019_;
   }

   @Override
   public boolean hasTitle() {
      return this.spr_u21AE_;
   }

   @Override
   public AxisPositionType getPosition() {
      return this.spr_u2326_;
   }

   @Override
   public int getGapWidth() {
      return (int)(this.spr_u232C_ * 100.0F);
   }

   @Override
   public IChartEffectFormat getChartEffectFormat() {
      return this.spr_u233B_;
   }

   @Override
   public void setUnderflowBinValue(double d0) {
      this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u253E__u3020_/* $VF was: spr┾〠 */(d0);
   }

   public void spr_u322F__u20E0__u3020_/* $VF was: spr㈯⃠〠 */(sprmqba sprmqba, sprebca sprebca) {
   }

   public void spr_u25A5__u3020_/* $VF was: spr▥〠 */(sprwvn sprwvn, int i, sprebca sprebca) {
      int a;
      for (int k = a = 0; k < sprwvn.size(); k = ++a) {
         sprmqba ax;
         if ((ax = (sprmqba)sprwvn.get(a)).spr_u2020_.spr_u201D_ == this.spr_uFE3C_) {
            label47: {
               try {
                  this.spr_uFE3C__u3020_/* $VF was: spr︼〠 */(ax, sprebca, sprwvn);
               } catch (IllegalAccessException illegalaccessexception) {
                  k = i;
                  illegalaccessexception.printStackTrace();
                  break label47;
               } catch (InvocationTargetException invocationtargetexception) {
                  k = i;
                  invocationtargetexception.printStackTrace();
                  break label47;
               } catch (InstantiationException instantiationexception) {
                  k = i;
                  instantiationexception.printStackTrace();
                  break label47;
               }

               k = i;
            }

            if (k == 1) {
               if (this.spr_u233A_) {
                  if (this.spr_u2242_ == sprzaca.spr_u2026_) {
                     sprqzba sprqzba = (sprqzba)ax;
                     this.spr_u2504__u3027_/* $VF was: spr┄〧 */(sprqzba);
                  } else {
                     sprwnba sprwnbax = new sprwnba();
                     spr_u2531__u3020_/* $VF was: spr┱〠 */(sprwnbax, ax);
                     sprwvn.set(a, sprwnbax);
                     this.spr_u2532__u3020_/* $VF was: spr┲〠 */(sprwnbax, sprebca);
                  }
               } else if (this.spr_u2242_ == sprzaca.spr_u2018_) {
                  sprqzba sprqzbax = new sprqzba();
                  sprqzbax.spr_u201C_ = new sprvyba();
                  sprqzbax.spr_u201C_.spr_u2031_ = false;
                  spr_u2531__u3020_/* $VF was: spr┱〠 */(sprqzbax, ax);
                  sprwvn.set(a, sprqzbax);
                  this.spr_u2504__u3027_/* $VF was: spr┄〧 */(sprqzbax);
               } else {
                  sprwnba sprwnba = (sprwnba)ax;
                  this.spr_u2532__u3020_/* $VF was: spr┲〠 */(sprwnba, sprebca);
               }
            } else if (i == 0) {
               if (this.spr_u233A_) {
                  sprqzba sprqzba = (sprqzba)ax;
                  this.spr_u2504__u3027_/* $VF was: spr┄〧 */(sprqzba);
               } else {
                  sprytba sprytba = (sprytba)ax;
                  this.spr_u00A7__u3027_/* $VF was: spr§〧 */(sprytba, sprebca);
               }
            } else if (i == 2) {
               spravba spravba = (spravba)ax;
               this.spr_u2512__u3020_/* $VF was: spr┒〠 */(spravba, sprebca);
            }
         }
      }
   }

   public int spr_u257B__u3020_/* $VF was: spr╻〠 */() {
      return this.spr_uFE3C_;
   }

   public sprlzba spr_u2540__u3020_/* $VF was: spr╀〠 */() {
      return this.spr_u00AC_;
   }

   @Override
   public float getCrossAt() {
      return this.spr_u00A9_;
   }

   @Override
   public void isVisible(boolean i) {
      this.spr_u2046_ = i ? TriState.TRUE : TriState.FALSE;
   }

   @Override
   public void setGapWidth(int i) {
      if (i >= 0 && i <= 500) {
         this.spr_u232C_ = i / 100.0F;
      } else {
         throw new sprquha(
            spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */(" 3\u0014)\u0012z\u00156\u000f9\u0003z\u00074\u00016\u0003z\u00152\t/\n>F8\u0003z\u0002?\u0001(\u0003?FjF.\tzSjVt")
         );
      }
   }

   @Override
   public boolean isAutoMin() {
      return this.spr_u224C_;
   }

   @Override
   public double getBinWidth() {
      return this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u21A0__u3027_/* $VF was: spr↠〧 */();
   }

   @Override
   public boolean hasDataSource() {
      return this.spr_u2243_;
   }

   @Override
   public int getNumberOfBins() {
      return this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u258A__u3020_/* $VF was: spr▊〠 */();
   }

   @Override
   public boolean isVisible() {
      return this.spr_u2046_ == TriState.TRUE;
   }

   @Override
   public void setMajorUnit(float f) {
      this.spr_u21A1_ = f;
   }

   @Override
   public void hasMultiLvlLbl(boolean i) {
      if (this.spr_uFEFF__u2014_ == null) {
         this.spr_uFEFF__u2014_ = new sprunba();
         this.spr_uFEFF__u2014_.spr_u201D_ = !i;
      } else {
         this.spr_uFEFF__u2014_.spr_u201D_ = !i;
      }
   }

   @Override
   public double getOverflowBinValue() {
      return this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u2502__u3027_/* $VF was: spr│〧 */();
   }

   public TextLineFormat spr_u2327__u3027_/* $VF was: spr⌧〧 */() {
      return this.spr_u222C_;
   }

   @Override
   public void setNumberOfBins(int i) {
      if (i > 31999) {
         i = 31999;
      }

      this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u250C__u3027_/* $VF was: spr┌〧 */(i);
   }

   @Override
   public boolean isReversed() {
      return this.spr_u2013_;
   }

   @Override
   public void setTickLabelSpacing(long i) {
      if ((i & 4294967295L) <= 0L) {
         try {
            throw new AppException(sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("@8\u007f7e?mv\u007f7e#ll);|%}vk3)1{3h\"l$)\"a7gv9"));
         } catch (AppException appexception) {
            appexception.printStackTrace();
         }
      }

      this.spr_u2023_ = i;
   }

   @Override
   public void isMergeSameLabel(boolean i) {
      this.spr_u244A_ = (boolean)i;
   }

   @Override
   public float getTextRotationAngle() {
      return this.spr_u2328_.spr_u2021_;
   }

   @Override
   public boolean isLogScale() {
      return this.spr_u2026_;
   }

   @Override
   public void setBinWidth(double d0) {
      this.spr_u2023__u3027_/* $VF was: spr‣〧 */().spr_u253B__u3020_/* $VF was: spr┻〠 */(d0);
   }

   @Override
   public ChartBaseUnitType getBaseUnitScale() {
      if (this.spr_uFE3B_ == null) {
         this.spr_uFE3B_ = ChartBaseUnitType.DAYS;
      }

      return this.spr_uFE3B_;
   }

   private static void spr_u2531__u3020_(sprmqba targetAxis, sprmqba sourceAxis) {
      targetAxis.spr_u2020_ = new sprlgca();
      targetAxis.spr_u2020_.spr_u201D_ = sourceAxis.spr_u2020_.spr_u201D_;
      targetAxis.spr_u00B6_ = new sprgcca();
      targetAxis.spr_u00B6_.spr_u203C_ = sourceAxis.spr_u00B6_.spr_u203C_;
      targetAxis.spr_u00AE_ = sourceAxis.spr_u00AE_;
      if (sourceAxis.spr_u00AE_ != null) {
         targetAxis.spr_u00AE_.spr_u2031_ = sourceAxis.spr_u00AE_.spr_u2031_;
         targetAxis.spr_u203B_ = sourceAxis.spr_u203B_;
         if (targetAxis.spr_u203B_ != null) {
            targetAxis.spr_u2022_ = sourceAxis.spr_u2022_;
         }
      }

      targetAxis.spr_uFE3B_ = sourceAxis.spr_uFE3B_;
      targetAxis.spr_u2046_ = sourceAxis.spr_u2046_;
      targetAxis.spr_u203C_ = sourceAxis.spr_u203C_;
      targetAxis.spr_u2018_ = sourceAxis.spr_u2018_;
      targetAxis.spr_u2122_ = sourceAxis.spr_u2122_;
      targetAxis.spr_u00A7_ = sourceAxis.spr_u00A7_;
      targetAxis.spr_u00A9_ = sourceAxis.spr_u00A9_;
      targetAxis.spr_u2019_ = sourceAxis.spr_u2019_;
      targetAxis.spr_u2021_ = sourceAxis.spr_u2021_;
      targetAxis.spr_u201C_ = sourceAxis.spr_u201C_;
      targetAxis.spr_u2031_ = sourceAxis.spr_u2031_;
   }

   private void spr_u257F__u3020_(com.spire.presentation.packages.sprmqba arg0, com.spire.presentation.packages.sprebca arg1) {
      com.spire.presentation.packages.sprlgca recoveredValue0 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2020_;
      joinrecoveredValue1: {
if (recoveredValue0 == null) {
         int recoveredValue2 = this.spr_u00A9__u3027_();
         ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_uFE3C_ = recoveredValue2;
         
         break joinrecoveredValue1;
      } else {
         com.spire.presentation.packages.sprlgca recoveredValue4 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2020_;
         int recoveredValue5 = ((com.spire.presentation.packages.sprlgca)(recoveredValue4)).spr_u201D_;
         ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_uFE3C_ = recoveredValue5;
         
         break joinrecoveredValue1;
      }
      }
      com.spire.presentation.packages.sprgcca recoveredValue7 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00B6_;
      joinrecoveredValue8: {
if (recoveredValue7 == null) {
         
         break joinrecoveredValue8;
      } else {
         com.spire.presentation.packages.sprgcca recoveredValue10 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00B6_;
         com.spire.presentation.charts.AxisPositionType recoveredValue11 = ((com.spire.presentation.packages.sprgcca)(recoveredValue10)).spr_u203C_;
         ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2326_ = recoveredValue11;
         
         break joinrecoveredValue8;
      }
      }
      com.spire.presentation.packages.sprjaca recoveredValue13 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00AE_;
      if (recoveredValue13 == null) {
         com.spire.presentation.packages.sprwlba recoveredValue14 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
         joinrecoveredValue15: {
   if (recoveredValue14 == null) {
            
            break joinrecoveredValue15;
         } else {
            com.spire.presentation.packages.sprwlba recoveredValue17 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
            com.spire.presentation.packages.sprmuba recoveredValue18 = ((com.spire.presentation.packages.sprwlba)(recoveredValue17)).spr_u2026_;
            joinrecoveredValue19: {
      if (recoveredValue18 == null) {
               
               break joinrecoveredValue19;
            } else {
               ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u21C7_ = ((0 & 1) != 0);
               
               break joinrecoveredValue19;
            }
            }
            boolean recoveredValue22 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u21C7_;
            joinrecoveredValue23: {
      if ((recoveredValue22 ? 1 : 0) != 0) {
               
               break joinrecoveredValue23;
            } else {
               com.spire.presentation.packages.sprwlba recoveredValue25 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
               com.spire.presentation.packages.sprmuba recoveredValue26 = ((com.spire.presentation.packages.sprwlba)(recoveredValue25)).spr_u2026_;
               if (recoveredValue26 == null) {
                  
                  break joinrecoveredValue23;
               } else {
                  com.spire.presentation.packages.sprwlba recoveredValue28 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
                  com.spire.presentation.packages.sprmuba recoveredValue29 = ((com.spire.presentation.packages.sprwlba)(recoveredValue28)).spr_u2026_;
                  double recoveredValue30 = ((com.spire.presentation.packages.sprmuba)(recoveredValue29)).spr_u201D_;
                  ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u201D_ = recoveredValue30;
                  
                  break joinrecoveredValue23;
               }
            }
            }
            com.spire.presentation.packages.sprwlba recoveredValue32 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
            com.spire.presentation.packages.sprvlba recoveredValue33 = ((com.spire.presentation.packages.sprwlba)(recoveredValue32)).spr_u203C_;
            joinrecoveredValue34: {
      if (recoveredValue33 == null) {
               
               break joinrecoveredValue34;
            } else {
               ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u224C_ = ((0 & 1) != 0);
               
               break joinrecoveredValue34;
            }
            }
            boolean recoveredValue37 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u224C_;
            joinrecoveredValue38: {
      if ((recoveredValue37 ? 1 : 0) != 0) {
               
               break joinrecoveredValue38;
            } else {
               com.spire.presentation.packages.sprwlba recoveredValue40 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
               com.spire.presentation.packages.sprvlba recoveredValue41 = ((com.spire.presentation.packages.sprwlba)(recoveredValue40)).spr_u203C_;
               if (recoveredValue41 == null) {
                  
                  break joinrecoveredValue38;
               } else {
                  com.spire.presentation.packages.sprwlba recoveredValue43 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
                  com.spire.presentation.packages.sprvlba recoveredValue44 = ((com.spire.presentation.packages.sprwlba)(recoveredValue43)).spr_u203C_;
                  java.lang.Double recoveredValue45 = ((com.spire.presentation.packages.sprvlba)(recoveredValue44)).spr_u201D_;
                  double recoveredValue46 = ((java.lang.Double)(recoveredValue45)).doubleValue();
                  ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u222B_ = recoveredValue46;
                  
                  break joinrecoveredValue38;
               }
            }
            }
            com.spire.presentation.packages.sprwlba recoveredValue48 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
            com.spire.presentation.packages.sprnsba recoveredValue49 = ((com.spire.presentation.packages.sprwlba)(recoveredValue48)).spr_u2031_;
            joinrecoveredValue50: {
      if (recoveredValue49 == null) {
               
               break joinrecoveredValue50;
            } else {
               ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2026_ = ((1 & 1) != 0);
               com.spire.presentation.packages.sprwlba recoveredValue52 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
               com.spire.presentation.packages.sprnsba recoveredValue53 = ((com.spire.presentation.packages.sprwlba)(recoveredValue52)).spr_u2031_;
               int recoveredValue54 = ((com.spire.presentation.packages.sprnsba)(recoveredValue53)).spr_u201D_;
               ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2042_ = recoveredValue54;
               
               break joinrecoveredValue50;
            }
            }
            com.spire.presentation.packages.sprwlba recoveredValue56 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
            com.spire.presentation.packages.sprzdca recoveredValue57 = ((com.spire.presentation.packages.sprwlba)(recoveredValue56)).spr_u201C_;
            joinrecoveredValue58: {
      if (recoveredValue57 == null) {
               
               break joinrecoveredValue58;
            } else {
               com.spire.presentation.packages.sprwlba recoveredValue60 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
               com.spire.presentation.packages.sprzdca recoveredValue61 = ((com.spire.presentation.packages.sprwlba)(recoveredValue60)).spr_u201C_;
               com.spire.presentation.packages.sprrwba recoveredValue62 = ((com.spire.presentation.packages.sprzdca)(recoveredValue61)).spr_u201D_;
               com.spire.presentation.packages.sprrwba recoveredValue63 = com.spire.presentation.packages.sprrwba.spr_u203C_;
               int recoveredValue67;
               joinrecoveredValue64: {
         if (((java.lang.Object)(recoveredValue62)) != ((java.lang.Object)(recoveredValue63))) {
                  recoveredValue67 = (int)(0);
                  break joinrecoveredValue64;
               } else {
                  recoveredValue67 = (int)(1);
                  break joinrecoveredValue64;
               }
               }
               ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2013_ = ((recoveredValue67 & 1) != 0);
               
               break joinrecoveredValue58;
            }
            }
            com.spire.presentation.packages.sprwlba recoveredValue69 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
            java.lang.Float recoveredValue70 = ((com.spire.presentation.packages.sprwlba)(recoveredValue69)).spr_u201D_;
            if (recoveredValue70 == null) {
               
               break joinrecoveredValue15;
            } else {
               com.spire.presentation.packages.sprwlba recoveredValue72 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
               java.lang.Float recoveredValue73 = ((com.spire.presentation.packages.sprwlba)(recoveredValue72)).spr_u201D_;
               float recoveredValue74 = ((java.lang.Float)(recoveredValue73)).floatValue();
               ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232C_ = recoveredValue74;
               
               break joinrecoveredValue15;
            }
         }
         }
         com.spire.presentation.packages.sprjyba recoveredValue76 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2046_;
         joinrecoveredValue77: {
   if (recoveredValue76 == null) {
            
            break joinrecoveredValue77;
         } else {
            com.spire.presentation.packages.sprjyba recoveredValue79 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2046_;
            com.spire.presentation.TriState recoveredValue80 = ((com.spire.presentation.packages.sprjyba)(recoveredValue79)).spr_u201D_;
            com.spire.presentation.TriState recoveredValue81 = com.spire.presentation.TriState.TRUE;
            if (((java.lang.Object)(recoveredValue80)) != ((java.lang.Object)(recoveredValue81))) {
               com.spire.presentation.packages.sprjyba recoveredValue82 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2046_;
               com.spire.presentation.TriState recoveredValue83 = ((com.spire.presentation.packages.sprjyba)(recoveredValue82)).spr_u201D_;
               com.spire.presentation.TriState recoveredValue84 = com.spire.presentation.TriState.FALSE;
               if (((java.lang.Object)(recoveredValue83)) != ((java.lang.Object)(recoveredValue84))) {
                  com.spire.presentation.packages.sprjyba recoveredValue85 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2046_;
                  com.spire.presentation.TriState recoveredValue86 = ((com.spire.presentation.packages.sprjyba)(recoveredValue85)).spr_u201D_;
                  com.spire.presentation.TriState recoveredValue87 = com.spire.presentation.TriState.NULL;
                  joinrecoveredValue88: {
            if (((java.lang.Object)(recoveredValue86)) != ((java.lang.Object)(recoveredValue87))) {
                     
                     break joinrecoveredValue88;
                  } else {
                     com.spire.presentation.TriState recoveredValue90 = com.spire.presentation.TriState.NULL;
                     ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2046_ = recoveredValue90;
                     
                     break joinrecoveredValue88;
                  }
                  }
                  
                  break joinrecoveredValue77;
               } else {
                  com.spire.presentation.TriState recoveredValue93 = com.spire.presentation.TriState.TRUE;
                  ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2046_ = recoveredValue93;
                  
                  break joinrecoveredValue77;
               }
            } else {
               com.spire.presentation.TriState recoveredValue95 = com.spire.presentation.TriState.FALSE;
               ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2046_ = recoveredValue95;
               
               break joinrecoveredValue77;
            }
         }
         }
         com.spire.presentation.charts.ChartType recoveredValue97 = ((com.spire.presentation.packages.sprebca)(arg1)).getType();
         boolean recoveredValue98 = com.spire.presentation.packages.sprebca.spr_u2588__u3028_((com.spire.presentation.charts.ChartType)(recoveredValue97));
         joinrecoveredValue99: {
   if ((recoveredValue98 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprnmba recoveredValue100 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u203C_;
            joinrecoveredValue101: {
      if (recoveredValue100 == null) {
               com.spire.presentation.charts.TickMarkType recoveredValue102 = com.spire.presentation.charts.TickMarkType.TICK_MARK_OUTSIDE;
               ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2031_ = recoveredValue102;
               
               break joinrecoveredValue101;
            } else {
               com.spire.presentation.packages.sprnmba recoveredValue104 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u203C_;
               com.spire.presentation.charts.TickMarkType recoveredValue105 = ((com.spire.presentation.packages.sprnmba)(recoveredValue104)).spr_u2026_;
               ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2031_ = recoveredValue105;
               
               break joinrecoveredValue101;
            }
            }
            com.spire.presentation.packages.sprmnba recoveredValue107 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2018_;
            if (recoveredValue107 == null) {
               com.spire.presentation.charts.TickMarkType recoveredValue108 = com.spire.presentation.charts.TickMarkType.TICK_MARK_NONE;
               ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2019_ = recoveredValue108;
               
               break joinrecoveredValue99;
            } else {
               com.spire.presentation.packages.sprmnba recoveredValue110 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2018_;
               com.spire.presentation.charts.TickMarkType recoveredValue111 = ((com.spire.presentation.packages.sprmnba)(recoveredValue110)).spr_u201D_;
               ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2019_ = recoveredValue111;
               
               break joinrecoveredValue99;
            }
         } else {
            com.spire.presentation.packages.sprnmba recoveredValue113 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u203C_;
            joinrecoveredValue114: {
      if (recoveredValue113 == null) {
               
               break joinrecoveredValue114;
            } else {
               com.spire.presentation.packages.sprnmba recoveredValue116 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u203C_;
               com.spire.presentation.charts.TickMarkType recoveredValue117 = ((com.spire.presentation.packages.sprnmba)(recoveredValue116)).spr_u2026_;
               ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2031_ = recoveredValue117;
               
               break joinrecoveredValue114;
            }
            }
            com.spire.presentation.packages.sprmnba recoveredValue119 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2018_;
            if (recoveredValue119 == null) {
               
               break joinrecoveredValue99;
            } else {
               com.spire.presentation.packages.sprmnba recoveredValue121 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2018_;
               com.spire.presentation.charts.TickMarkType recoveredValue122 = ((com.spire.presentation.packages.sprmnba)(recoveredValue121)).spr_u201D_;
               ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2019_ = recoveredValue122;
               
               break joinrecoveredValue99;
            }
         }
         }
         com.spire.presentation.packages.sprwvba recoveredValue124 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2122_;
         joinrecoveredValue125: {
   if (recoveredValue124 == null) {
            
            break joinrecoveredValue125;
         } else {
            com.spire.presentation.packages.sprwvba recoveredValue127 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2122_;
            com.spire.presentation.charts.TickLabelPositionType recoveredValue128 = ((com.spire.presentation.packages.sprwvba)(recoveredValue127)).spr_u201D_;
            ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232D_ = recoveredValue128;
            
            break joinrecoveredValue125;
         }
         }
         com.spire.presentation.packages.sprecz recoveredValue130 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A7_;
         joinrecoveredValue131: {
   if (recoveredValue130 == null) {
            
            break joinrecoveredValue131;
         } else {
            com.spire.presentation.TextLineFormat recoveredValue133 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u222C_;
            com.spire.presentation.packages.sprecz recoveredValue134 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A7_;
            java.lang.String recoveredValue135 = "ln";
            java.lang.String recoveredValue136 = "http://schemas.openxmlformats.org/drawingml/2006/main";
            com.spire.presentation.packages.sprhfr recoveredValue137 = ((com.spire.presentation.packages.sprecz)(recoveredValue134)).spr_u2120__u253A_((java.lang.String)(recoveredValue135), (java.lang.String)(recoveredValue136));
            ((com.spire.presentation.TextLineFormat)(recoveredValue133)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue137));
            
            break joinrecoveredValue131;
         }
         }
         com.spire.presentation.TextLineFormat recoveredValue139 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u224B_;
         com.spire.presentation.drawing.LineFillFormat recoveredValue140 = ((com.spire.presentation.TextLineFormat)(recoveredValue139)).getFillFormat();
         com.spire.presentation.drawing.FillFormatType recoveredValue141 = com.spire.presentation.drawing.FillFormatType.NONE;
         ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue140)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue141));
         com.spire.presentation.TextLineFormat recoveredValue142 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2327_;
         com.spire.presentation.drawing.LineFillFormat recoveredValue143 = ((com.spire.presentation.TextLineFormat)(recoveredValue142)).getFillFormat();
         com.spire.presentation.drawing.FillFormatType recoveredValue144 = com.spire.presentation.drawing.FillFormatType.NONE;
         ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue143)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue144));
         com.spire.presentation.packages.sprznba recoveredValue145 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A9_;
         joinrecoveredValue146: {
   if (recoveredValue145 == null) {
            
            break joinrecoveredValue146;
         } else {
            com.spire.presentation.TextLineFormat recoveredValue149 = new com.spire.presentation.TextLineFormat((com.spire.presentation.ISlideComponent)(null));
            ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2327_ = recoveredValue149;
            com.spire.presentation.packages.sprznba recoveredValue150 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A9_;
            com.spire.presentation.packages.sprecz recoveredValue151 = ((com.spire.presentation.packages.sprznba)(recoveredValue150)).spr_u201D_;
            if (recoveredValue151 == null) {
               
               break joinrecoveredValue146;
            } else {
               com.spire.presentation.TextLineFormat recoveredValue153 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2327_;
               com.spire.presentation.packages.sprznba recoveredValue154 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A9_;
               com.spire.presentation.packages.sprecz recoveredValue155 = ((com.spire.presentation.packages.sprznba)(recoveredValue154)).spr_u201D_;
               java.lang.String recoveredValue156 = "ln";
               java.lang.String recoveredValue157 = "http://schemas.openxmlformats.org/drawingml/2006/main";
               com.spire.presentation.packages.sprhfr recoveredValue158 = ((com.spire.presentation.packages.sprecz)(recoveredValue155)).spr_u2120__u253A_((java.lang.String)(recoveredValue156), (java.lang.String)(recoveredValue157));
               ((com.spire.presentation.TextLineFormat)(recoveredValue153)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue158));
               
               break joinrecoveredValue146;
            }
         }
         }
         com.spire.presentation.packages.sprhoba recoveredValue160 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2019_;
         joinrecoveredValue161: {
   if (recoveredValue160 == null) {
            
            break joinrecoveredValue161;
         } else {
            com.spire.presentation.TextLineFormat recoveredValue164 = new com.spire.presentation.TextLineFormat((com.spire.presentation.ISlideComponent)(null));
            ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u224B_ = recoveredValue164;
            com.spire.presentation.packages.sprhoba recoveredValue165 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2019_;
            com.spire.presentation.packages.sprecz recoveredValue166 = ((com.spire.presentation.packages.sprhoba)(recoveredValue165)).spr_u2031_;
            if (recoveredValue166 == null) {
               
               break joinrecoveredValue161;
            } else {
               com.spire.presentation.TextLineFormat recoveredValue168 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u224B_;
               com.spire.presentation.packages.sprhoba recoveredValue169 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2019_;
               com.spire.presentation.packages.sprecz recoveredValue170 = ((com.spire.presentation.packages.sprhoba)(recoveredValue169)).spr_u2031_;
               java.lang.String recoveredValue171 = "ln";
               java.lang.String recoveredValue172 = "http://schemas.openxmlformats.org/drawingml/2006/main";
               com.spire.presentation.packages.sprhfr recoveredValue173 = ((com.spire.presentation.packages.sprecz)(recoveredValue170)).spr_u2120__u253A_((java.lang.String)(recoveredValue171), (java.lang.String)(recoveredValue172));
               ((com.spire.presentation.TextLineFormat)(recoveredValue168)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue173));
               
               break joinrecoveredValue161;
            }
         }
         }
         com.spire.presentation.packages.sprzoba recoveredValue175 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2021_;
         joinrecoveredValue176: {
   if (recoveredValue175 == null) {
            ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u21AE_ = ((0 & 1) != 0);
            tryExitrecoveredValue177: {
      try {
               com.spire.presentation.charts.entity.ChartTextArea recoveredValue180 = new com.spire.presentation.charts.entity.ChartTextArea((com.spire.presentation.packages.sprzoba)(null), (com.spire.presentation.packages.sprebca)((((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_uFE34_)));
               ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u222D_ = recoveredValue180;
               
               break tryExitrecoveredValue177;
            } catch (java.lang.Exception recoveredValue182) {
               ((java.lang.Exception)(recoveredValue182)).printStackTrace();
               
               break joinrecoveredValue176;
            }
            }
            
            break joinrecoveredValue176;
         } else {
            ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u21AE_ = ((1 & 1) != 0);
            tryExitrecoveredValue185: {
      try {
               com.spire.presentation.charts.entity.ChartTextArea recoveredValue189 = new com.spire.presentation.charts.entity.ChartTextArea((com.spire.presentation.packages.sprzoba)((((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2021_)), (com.spire.presentation.packages.sprebca)((((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_uFE34_)));
               ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u222D_ = recoveredValue189;
               
               break tryExitrecoveredValue185;
            } catch (java.lang.Exception recoveredValue191) {
               ((java.lang.Exception)(recoveredValue191)).printStackTrace();
               
               break joinrecoveredValue176;
            }
            }
            
            break joinrecoveredValue176;
         }
         }
         com.spire.presentation.packages.sprecz recoveredValue194 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A7_;
         joinrecoveredValue195: {
   if (recoveredValue194 == null) {
            tryExitrecoveredValue196: {
      try {
               com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue198 = new com.spire.presentation.charts.entity.ChartEffectFormat();
               ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u233B_ = recoveredValue198;
               
               break tryExitrecoveredValue196;
            } catch (java.lang.Exception recoveredValue200) {
               ((java.lang.Exception)(recoveredValue200)).printStackTrace();
               
               break joinrecoveredValue195;
            }
            }
            
            break joinrecoveredValue195;
         } else {
            tryExitrecoveredValue203: {
      try {
               com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue206 = new com.spire.presentation.charts.entity.ChartEffectFormat((com.spire.presentation.packages.sprhfr)((((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A7_)), (com.spire.presentation.packages.sprebca)(null));
               ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u233B_ = recoveredValue206;
               
               break tryExitrecoveredValue203;
            } catch (java.lang.Exception recoveredValue208) {
               ((java.lang.Exception)(recoveredValue208)).printStackTrace();
               
               break joinrecoveredValue195;
            }
            }
            
            break joinrecoveredValue195;
         }
         }
         com.spire.presentation.packages.sprxbca recoveredValue211 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u201C_;
         joinrecoveredValue212: {
   if (recoveredValue211 == null) {
            com.spire.presentation.packages.sprxbca recoveredValue215 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)((((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_uFE34_)));
            ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2328_ = recoveredValue215;
            tryExitrecoveredValue216: {
      try {
               com.spire.presentation.packages.sprxbca recoveredValue217 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2328_;
               com.spire.presentation.collections.ParagraphCollection recoveredValue218 = ((com.spire.presentation.packages.sprxbca)(recoveredValue217)).getParagraphs();
               com.spire.presentation.ParagraphEx recoveredValue220 = new com.spire.presentation.ParagraphEx();
               int recoveredValue221 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue218)).append((com.spire.presentation.ParagraphEx)(recoveredValue220));
               
               break tryExitrecoveredValue216;
            } catch (com.spire.presentation.DocumentEditException recoveredValue223) {
               ((com.spire.presentation.DocumentEditException)(recoveredValue223)).printStackTrace();
               
               break joinrecoveredValue212;
            } catch (java.lang.Exception recoveredValue225) {
               ((java.lang.Exception)(recoveredValue225)).printStackTrace();
               
               break joinrecoveredValue212;
            }
            }
            
            break joinrecoveredValue212;
         } else {
            com.spire.presentation.packages.sprxbca recoveredValue228 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u201C_;
            ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2328_ = recoveredValue228;
            
            break joinrecoveredValue212;
         }
         }
         com.spire.presentation.packages.sprtpba recoveredValue230 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2031_;
         joinrecoveredValue231: {
   if (recoveredValue230 == null) {
            
            break joinrecoveredValue231;
         } else {
            com.spire.presentation.packages.sprtpba recoveredValue233 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2031_;
            boolean recoveredValue234 = ((com.spire.presentation.packages.sprtpba)(recoveredValue233)).spr_u2031_;
            ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2243_ = recoveredValue234;
            com.spire.presentation.packages.sprtpba recoveredValue235 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2031_;
            java.lang.String recoveredValue236 = ((com.spire.presentation.packages.sprtpba)(recoveredValue235)).spr_u203C_;
            ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2020_ = recoveredValue236;
            
            break joinrecoveredValue231;
         }
         }
         com.spire.presentation.packages.sprwsba recoveredValue238 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2026_;
         joinrecoveredValue239: {
   if (recoveredValue238 == null) {
            
            break joinrecoveredValue239;
         } else {
            ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AE_ = ((1 & 1) != 0);
            
            break joinrecoveredValue239;
         }
         }
         return;
      } else {
         com.spire.presentation.packages.sprjaca recoveredValue242 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00AE_;
         int recoveredValue243 = ((com.spire.presentation.packages.sprjaca)(recoveredValue242)).spr_u2031_;
         ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u201C_ = recoveredValue243;
         com.spire.presentation.packages.sprebca recoveredValue244 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_uFE34_;
         com.spire.presentation.packages.sprgxba recoveredValue245 = ((com.spire.presentation.packages.sprebca)(recoveredValue244)).spr_u00B6_;
         com.spire.presentation.packages.sprgpba recoveredValue246 = ((com.spire.presentation.packages.sprgxba)(recoveredValue245)).spr_u203C_;
         com.spire.presentation.packages.sprwvn recoveredValue247 = ((com.spire.presentation.packages.sprgpba)(recoveredValue246)).spr_u2018_;
         java.util.Iterator recoveredValue248 = ((java.lang.Iterable)(recoveredValue247)).iterator();
         java.util.Iterator recoveredValue249 = recoveredValue248;
         looprecoveredValue250: while (true) {
            boolean recoveredValue251 = ((java.util.Iterator)(recoveredValue249)).hasNext();
            if ((recoveredValue251 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprwlba recoveredValue252 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
               joinrecoveredValue253: {
         if (recoveredValue252 == null) {
                  
                  break joinrecoveredValue253;
               } else {
                  com.spire.presentation.packages.sprwlba recoveredValue255 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
                  com.spire.presentation.packages.sprmuba recoveredValue256 = ((com.spire.presentation.packages.sprwlba)(recoveredValue255)).spr_u2026_;
                  joinrecoveredValue257: {
            if (recoveredValue256 == null) {
                     
                     break joinrecoveredValue257;
                  } else {
                     ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u21C7_ = ((0 & 1) != 0);
                     
                     break joinrecoveredValue257;
                  }
                  }
                  boolean recoveredValue260 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u21C7_;
                  joinrecoveredValue261: {
            if ((recoveredValue260 ? 1 : 0) != 0) {
                     
                     break joinrecoveredValue261;
                  } else {
                     com.spire.presentation.packages.sprwlba recoveredValue263 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
                     com.spire.presentation.packages.sprmuba recoveredValue264 = ((com.spire.presentation.packages.sprwlba)(recoveredValue263)).spr_u2026_;
                     if (recoveredValue264 == null) {
                        
                        break joinrecoveredValue261;
                     } else {
                        com.spire.presentation.packages.sprwlba recoveredValue266 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
                        com.spire.presentation.packages.sprmuba recoveredValue267 = ((com.spire.presentation.packages.sprwlba)(recoveredValue266)).spr_u2026_;
                        double recoveredValue268 = ((com.spire.presentation.packages.sprmuba)(recoveredValue267)).spr_u201D_;
                        ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u201D_ = recoveredValue268;
                        
                        break joinrecoveredValue261;
                     }
                  }
                  }
                  com.spire.presentation.packages.sprwlba recoveredValue270 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
                  com.spire.presentation.packages.sprvlba recoveredValue271 = ((com.spire.presentation.packages.sprwlba)(recoveredValue270)).spr_u203C_;
                  joinrecoveredValue272: {
            if (recoveredValue271 == null) {
                     
                     break joinrecoveredValue272;
                  } else {
                     ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u224C_ = ((0 & 1) != 0);
                     
                     break joinrecoveredValue272;
                  }
                  }
                  boolean recoveredValue275 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u224C_;
                  joinrecoveredValue276: {
            if ((recoveredValue275 ? 1 : 0) != 0) {
                     
                     break joinrecoveredValue276;
                  } else {
                     com.spire.presentation.packages.sprwlba recoveredValue278 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
                     com.spire.presentation.packages.sprvlba recoveredValue279 = ((com.spire.presentation.packages.sprwlba)(recoveredValue278)).spr_u203C_;
                     if (recoveredValue279 == null) {
                        
                        break joinrecoveredValue276;
                     } else {
                        com.spire.presentation.packages.sprwlba recoveredValue281 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
                        com.spire.presentation.packages.sprvlba recoveredValue282 = ((com.spire.presentation.packages.sprwlba)(recoveredValue281)).spr_u203C_;
                        java.lang.Double recoveredValue283 = ((com.spire.presentation.packages.sprvlba)(recoveredValue282)).spr_u201D_;
                        double recoveredValue284 = ((java.lang.Double)(recoveredValue283)).doubleValue();
                        ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u222B_ = recoveredValue284;
                        
                        break joinrecoveredValue276;
                     }
                  }
                  }
                  com.spire.presentation.packages.sprwlba recoveredValue286 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
                  com.spire.presentation.packages.sprnsba recoveredValue287 = ((com.spire.presentation.packages.sprwlba)(recoveredValue286)).spr_u2031_;
                  joinrecoveredValue288: {
            if (recoveredValue287 == null) {
                     
                     break joinrecoveredValue288;
                  } else {
                     ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2026_ = ((1 & 1) != 0);
                     com.spire.presentation.packages.sprwlba recoveredValue290 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
                     com.spire.presentation.packages.sprnsba recoveredValue291 = ((com.spire.presentation.packages.sprwlba)(recoveredValue290)).spr_u2031_;
                     int recoveredValue292 = ((com.spire.presentation.packages.sprnsba)(recoveredValue291)).spr_u201D_;
                     ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2042_ = recoveredValue292;
                     
                     break joinrecoveredValue288;
                  }
                  }
                  com.spire.presentation.packages.sprwlba recoveredValue294 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
                  com.spire.presentation.packages.sprzdca recoveredValue295 = ((com.spire.presentation.packages.sprwlba)(recoveredValue294)).spr_u201C_;
                  joinrecoveredValue296: {
            if (recoveredValue295 == null) {
                     
                     break joinrecoveredValue296;
                  } else {
                     com.spire.presentation.packages.sprwlba recoveredValue298 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
                     com.spire.presentation.packages.sprzdca recoveredValue299 = ((com.spire.presentation.packages.sprwlba)(recoveredValue298)).spr_u201C_;
                     com.spire.presentation.packages.sprrwba recoveredValue300 = ((com.spire.presentation.packages.sprzdca)(recoveredValue299)).spr_u201D_;
                     com.spire.presentation.packages.sprrwba recoveredValue301 = com.spire.presentation.packages.sprrwba.spr_u203C_;
                     int recoveredValue305;
                     joinrecoveredValue302: {
               if (((java.lang.Object)(recoveredValue300)) != ((java.lang.Object)(recoveredValue301))) {
                        recoveredValue305 = (int)(0);
                        break joinrecoveredValue302;
                     } else {
                        recoveredValue305 = (int)(1);
                        break joinrecoveredValue302;
                     }
                     }
                     ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2013_ = ((recoveredValue305 & 1) != 0);
                     
                     break joinrecoveredValue296;
                  }
                  }
                  com.spire.presentation.packages.sprwlba recoveredValue307 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
                  java.lang.Float recoveredValue308 = ((com.spire.presentation.packages.sprwlba)(recoveredValue307)).spr_u201D_;
                  if (recoveredValue308 == null) {
                     
                     break joinrecoveredValue253;
                  } else {
                     com.spire.presentation.packages.sprwlba recoveredValue310 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
                     java.lang.Float recoveredValue311 = ((com.spire.presentation.packages.sprwlba)(recoveredValue310)).spr_u201D_;
                     float recoveredValue312 = ((java.lang.Float)(recoveredValue311)).floatValue();
                     ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232C_ = recoveredValue312;
                     
                     break joinrecoveredValue253;
                  }
               }
               }
               com.spire.presentation.packages.sprjyba recoveredValue314 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2046_;
               joinrecoveredValue315: {
         if (recoveredValue314 == null) {
                  
                  break joinrecoveredValue315;
               } else {
                  com.spire.presentation.packages.sprjyba recoveredValue317 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2046_;
                  com.spire.presentation.TriState recoveredValue318 = ((com.spire.presentation.packages.sprjyba)(recoveredValue317)).spr_u201D_;
                  com.spire.presentation.TriState recoveredValue319 = com.spire.presentation.TriState.TRUE;
                  if (((java.lang.Object)(recoveredValue318)) != ((java.lang.Object)(recoveredValue319))) {
                     com.spire.presentation.packages.sprjyba recoveredValue320 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2046_;
                     com.spire.presentation.TriState recoveredValue321 = ((com.spire.presentation.packages.sprjyba)(recoveredValue320)).spr_u201D_;
                     com.spire.presentation.TriState recoveredValue322 = com.spire.presentation.TriState.FALSE;
                     if (((java.lang.Object)(recoveredValue321)) != ((java.lang.Object)(recoveredValue322))) {
                        com.spire.presentation.packages.sprjyba recoveredValue323 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2046_;
                        com.spire.presentation.TriState recoveredValue324 = ((com.spire.presentation.packages.sprjyba)(recoveredValue323)).spr_u201D_;
                        com.spire.presentation.TriState recoveredValue325 = com.spire.presentation.TriState.NULL;
                        joinrecoveredValue326: {
                  if (((java.lang.Object)(recoveredValue324)) != ((java.lang.Object)(recoveredValue325))) {
                           
                           break joinrecoveredValue326;
                        } else {
                           com.spire.presentation.TriState recoveredValue328 = com.spire.presentation.TriState.NULL;
                           ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2046_ = recoveredValue328;
                           
                           break joinrecoveredValue326;
                        }
                        }
                        
                        break joinrecoveredValue315;
                     } else {
                        com.spire.presentation.TriState recoveredValue331 = com.spire.presentation.TriState.TRUE;
                        ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2046_ = recoveredValue331;
                        
                        break joinrecoveredValue315;
                     }
                  } else {
                     com.spire.presentation.TriState recoveredValue333 = com.spire.presentation.TriState.FALSE;
                     ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2046_ = recoveredValue333;
                     
                     break joinrecoveredValue315;
                  }
               }
               }
               com.spire.presentation.charts.ChartType recoveredValue335 = ((com.spire.presentation.packages.sprebca)(arg1)).getType();
               boolean recoveredValue336 = com.spire.presentation.packages.sprebca.spr_u2588__u3028_((com.spire.presentation.charts.ChartType)(recoveredValue335));
               joinrecoveredValue337: {
         if ((recoveredValue336 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprnmba recoveredValue338 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u203C_;
                  joinrecoveredValue339: {
            if (recoveredValue338 == null) {
                     com.spire.presentation.charts.TickMarkType recoveredValue340 = com.spire.presentation.charts.TickMarkType.TICK_MARK_OUTSIDE;
                     ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2031_ = recoveredValue340;
                     
                     break joinrecoveredValue339;
                  } else {
                     com.spire.presentation.packages.sprnmba recoveredValue342 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u203C_;
                     com.spire.presentation.charts.TickMarkType recoveredValue343 = ((com.spire.presentation.packages.sprnmba)(recoveredValue342)).spr_u2026_;
                     ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2031_ = recoveredValue343;
                     
                     break joinrecoveredValue339;
                  }
                  }
                  com.spire.presentation.packages.sprmnba recoveredValue345 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2018_;
                  if (recoveredValue345 == null) {
                     com.spire.presentation.charts.TickMarkType recoveredValue346 = com.spire.presentation.charts.TickMarkType.TICK_MARK_NONE;
                     ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2019_ = recoveredValue346;
                     
                     break joinrecoveredValue337;
                  } else {
                     com.spire.presentation.packages.sprmnba recoveredValue348 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2018_;
                     com.spire.presentation.charts.TickMarkType recoveredValue349 = ((com.spire.presentation.packages.sprmnba)(recoveredValue348)).spr_u201D_;
                     ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2019_ = recoveredValue349;
                     
                     break joinrecoveredValue337;
                  }
               } else {
                  com.spire.presentation.packages.sprnmba recoveredValue351 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u203C_;
                  joinrecoveredValue352: {
            if (recoveredValue351 == null) {
                     
                     break joinrecoveredValue352;
                  } else {
                     com.spire.presentation.packages.sprnmba recoveredValue354 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u203C_;
                     com.spire.presentation.charts.TickMarkType recoveredValue355 = ((com.spire.presentation.packages.sprnmba)(recoveredValue354)).spr_u2026_;
                     ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2031_ = recoveredValue355;
                     
                     break joinrecoveredValue352;
                  }
                  }
                  com.spire.presentation.packages.sprmnba recoveredValue357 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2018_;
                  if (recoveredValue357 == null) {
                     
                     break joinrecoveredValue337;
                  } else {
                     com.spire.presentation.packages.sprmnba recoveredValue359 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2018_;
                     com.spire.presentation.charts.TickMarkType recoveredValue360 = ((com.spire.presentation.packages.sprmnba)(recoveredValue359)).spr_u201D_;
                     ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2019_ = recoveredValue360;
                     
                     break joinrecoveredValue337;
                  }
               }
               }
               com.spire.presentation.packages.sprwvba recoveredValue362 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2122_;
               joinrecoveredValue363: {
         if (recoveredValue362 == null) {
                  
                  break joinrecoveredValue363;
               } else {
                  com.spire.presentation.packages.sprwvba recoveredValue365 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2122_;
                  com.spire.presentation.charts.TickLabelPositionType recoveredValue366 = ((com.spire.presentation.packages.sprwvba)(recoveredValue365)).spr_u201D_;
                  ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232D_ = recoveredValue366;
                  
                  break joinrecoveredValue363;
               }
               }
               com.spire.presentation.packages.sprecz recoveredValue368 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A7_;
               joinrecoveredValue369: {
         if (recoveredValue368 == null) {
                  
                  break joinrecoveredValue369;
               } else {
                  com.spire.presentation.TextLineFormat recoveredValue371 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u222C_;
                  com.spire.presentation.packages.sprecz recoveredValue372 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A7_;
                  java.lang.String recoveredValue373 = "ln";
                  java.lang.String recoveredValue374 = "http://schemas.openxmlformats.org/drawingml/2006/main";
                  com.spire.presentation.packages.sprhfr recoveredValue375 = ((com.spire.presentation.packages.sprecz)(recoveredValue372)).spr_u2120__u253A_((java.lang.String)(recoveredValue373), (java.lang.String)(recoveredValue374));
                  ((com.spire.presentation.TextLineFormat)(recoveredValue371)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue375));
                  
                  break joinrecoveredValue369;
               }
               }
               com.spire.presentation.TextLineFormat recoveredValue377 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u224B_;
               com.spire.presentation.drawing.LineFillFormat recoveredValue378 = ((com.spire.presentation.TextLineFormat)(recoveredValue377)).getFillFormat();
               com.spire.presentation.drawing.FillFormatType recoveredValue379 = com.spire.presentation.drawing.FillFormatType.NONE;
               ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue378)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue379));
               com.spire.presentation.TextLineFormat recoveredValue380 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2327_;
               com.spire.presentation.drawing.LineFillFormat recoveredValue381 = ((com.spire.presentation.TextLineFormat)(recoveredValue380)).getFillFormat();
               com.spire.presentation.drawing.FillFormatType recoveredValue382 = com.spire.presentation.drawing.FillFormatType.NONE;
               ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue381)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue382));
               com.spire.presentation.packages.sprznba recoveredValue383 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A9_;
               joinrecoveredValue384: {
         if (recoveredValue383 == null) {
                  
                  break joinrecoveredValue384;
               } else {
                  com.spire.presentation.TextLineFormat recoveredValue387 = new com.spire.presentation.TextLineFormat((com.spire.presentation.ISlideComponent)(null));
                  ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2327_ = recoveredValue387;
                  com.spire.presentation.packages.sprznba recoveredValue388 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A9_;
                  com.spire.presentation.packages.sprecz recoveredValue389 = ((com.spire.presentation.packages.sprznba)(recoveredValue388)).spr_u201D_;
                  if (recoveredValue389 == null) {
                     
                     break joinrecoveredValue384;
                  } else {
                     com.spire.presentation.TextLineFormat recoveredValue391 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2327_;
                     com.spire.presentation.packages.sprznba recoveredValue392 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A9_;
                     com.spire.presentation.packages.sprecz recoveredValue393 = ((com.spire.presentation.packages.sprznba)(recoveredValue392)).spr_u201D_;
                     java.lang.String recoveredValue394 = "ln";
                     java.lang.String recoveredValue395 = "http://schemas.openxmlformats.org/drawingml/2006/main";
                     com.spire.presentation.packages.sprhfr recoveredValue396 = ((com.spire.presentation.packages.sprecz)(recoveredValue393)).spr_u2120__u253A_((java.lang.String)(recoveredValue394), (java.lang.String)(recoveredValue395));
                     ((com.spire.presentation.TextLineFormat)(recoveredValue391)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue396));
                     
                     break joinrecoveredValue384;
                  }
               }
               }
               com.spire.presentation.packages.sprhoba recoveredValue398 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2019_;
               joinrecoveredValue399: {
         if (recoveredValue398 == null) {
                  
                  break joinrecoveredValue399;
               } else {
                  com.spire.presentation.TextLineFormat recoveredValue402 = new com.spire.presentation.TextLineFormat((com.spire.presentation.ISlideComponent)(null));
                  ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u224B_ = recoveredValue402;
                  com.spire.presentation.packages.sprhoba recoveredValue403 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2019_;
                  com.spire.presentation.packages.sprecz recoveredValue404 = ((com.spire.presentation.packages.sprhoba)(recoveredValue403)).spr_u2031_;
                  if (recoveredValue404 == null) {
                     
                     break joinrecoveredValue399;
                  } else {
                     com.spire.presentation.TextLineFormat recoveredValue406 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u224B_;
                     com.spire.presentation.packages.sprhoba recoveredValue407 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2019_;
                     com.spire.presentation.packages.sprecz recoveredValue408 = ((com.spire.presentation.packages.sprhoba)(recoveredValue407)).spr_u2031_;
                     java.lang.String recoveredValue409 = "ln";
                     java.lang.String recoveredValue410 = "http://schemas.openxmlformats.org/drawingml/2006/main";
                     com.spire.presentation.packages.sprhfr recoveredValue411 = ((com.spire.presentation.packages.sprecz)(recoveredValue408)).spr_u2120__u253A_((java.lang.String)(recoveredValue409), (java.lang.String)(recoveredValue410));
                     ((com.spire.presentation.TextLineFormat)(recoveredValue406)).spr_u2504__u2538_((com.spire.presentation.packages.sprhfr)(recoveredValue411));
                     
                     break joinrecoveredValue399;
                  }
               }
               }
               com.spire.presentation.packages.sprzoba recoveredValue413 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2021_;
               joinrecoveredValue414: {
         if (recoveredValue413 == null) {
                  ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u21AE_ = ((0 & 1) != 0);
                  tryExitrecoveredValue415: {
            try {
                     com.spire.presentation.charts.entity.ChartTextArea recoveredValue418 = new com.spire.presentation.charts.entity.ChartTextArea((com.spire.presentation.packages.sprzoba)(null), (com.spire.presentation.packages.sprebca)((((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_uFE34_)));
                     ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u222D_ = recoveredValue418;
                     
                     break tryExitrecoveredValue415;
                  } catch (java.lang.Exception recoveredValue420) {
                     ((java.lang.Exception)(recoveredValue420)).printStackTrace();
                     
                     break joinrecoveredValue414;
                  }
                  }
                  
                  break joinrecoveredValue414;
               } else {
                  ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u21AE_ = ((1 & 1) != 0);
                  tryExitrecoveredValue423: {
            try {
                     com.spire.presentation.charts.entity.ChartTextArea recoveredValue427 = new com.spire.presentation.charts.entity.ChartTextArea((com.spire.presentation.packages.sprzoba)((((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2021_)), (com.spire.presentation.packages.sprebca)((((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_uFE34_)));
                     ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u222D_ = recoveredValue427;
                     
                     break tryExitrecoveredValue423;
                  } catch (java.lang.Exception recoveredValue429) {
                     ((java.lang.Exception)(recoveredValue429)).printStackTrace();
                     
                     break joinrecoveredValue414;
                  }
                  }
                  
                  break joinrecoveredValue414;
               }
               }
               com.spire.presentation.packages.sprecz recoveredValue432 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A7_;
               joinrecoveredValue433: {
         if (recoveredValue432 == null) {
                  tryExitrecoveredValue434: {
            try {
                     com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue436 = new com.spire.presentation.charts.entity.ChartEffectFormat();
                     ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u233B_ = recoveredValue436;
                     
                     break tryExitrecoveredValue434;
                  } catch (java.lang.Exception recoveredValue438) {
                     ((java.lang.Exception)(recoveredValue438)).printStackTrace();
                     
                     break joinrecoveredValue433;
                  }
                  }
                  
                  break joinrecoveredValue433;
               } else {
                  tryExitrecoveredValue441: {
            try {
                     com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue444 = new com.spire.presentation.charts.entity.ChartEffectFormat((com.spire.presentation.packages.sprhfr)((((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A7_)), (com.spire.presentation.packages.sprebca)(null));
                     ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u233B_ = recoveredValue444;
                     
                     break tryExitrecoveredValue441;
                  } catch (java.lang.Exception recoveredValue446) {
                     ((java.lang.Exception)(recoveredValue446)).printStackTrace();
                     
                     break joinrecoveredValue433;
                  }
                  }
                  
                  break joinrecoveredValue433;
               }
               }
               com.spire.presentation.packages.sprxbca recoveredValue449 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u201C_;
               joinrecoveredValue450: {
         if (recoveredValue449 == null) {
                  com.spire.presentation.packages.sprxbca recoveredValue453 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)((((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_uFE34_)));
                  ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2328_ = recoveredValue453;
                  tryExitrecoveredValue454: {
            try {
                     com.spire.presentation.packages.sprxbca recoveredValue455 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2328_;
                     com.spire.presentation.collections.ParagraphCollection recoveredValue456 = ((com.spire.presentation.packages.sprxbca)(recoveredValue455)).getParagraphs();
                     com.spire.presentation.ParagraphEx recoveredValue458 = new com.spire.presentation.ParagraphEx();
                     int recoveredValue459 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue456)).append((com.spire.presentation.ParagraphEx)(recoveredValue458));
                     
                     break tryExitrecoveredValue454;
                  } catch (com.spire.presentation.DocumentEditException recoveredValue461) {
                     ((com.spire.presentation.DocumentEditException)(recoveredValue461)).printStackTrace();
                     
                     break joinrecoveredValue450;
                  } catch (java.lang.Exception recoveredValue463) {
                     ((java.lang.Exception)(recoveredValue463)).printStackTrace();
                     
                     break joinrecoveredValue450;
                  }
                  }
                  
                  break joinrecoveredValue450;
               } else {
                  com.spire.presentation.packages.sprxbca recoveredValue466 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u201C_;
                  ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2328_ = recoveredValue466;
                  
                  break joinrecoveredValue450;
               }
               }
               com.spire.presentation.packages.sprtpba recoveredValue468 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2031_;
               joinrecoveredValue469: {
         if (recoveredValue468 == null) {
                  
                  break joinrecoveredValue469;
               } else {
                  com.spire.presentation.packages.sprtpba recoveredValue471 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2031_;
                  boolean recoveredValue472 = ((com.spire.presentation.packages.sprtpba)(recoveredValue471)).spr_u2031_;
                  ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2243_ = recoveredValue472;
                  com.spire.presentation.packages.sprtpba recoveredValue473 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2031_;
                  java.lang.String recoveredValue474 = ((com.spire.presentation.packages.sprtpba)(recoveredValue473)).spr_u203C_;
                  ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2020_ = recoveredValue474;
                  
                  break joinrecoveredValue469;
               }
               }
               com.spire.presentation.packages.sprwsba recoveredValue476 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2026_;
               joinrecoveredValue477: {
         if (recoveredValue476 == null) {
                  
                  break joinrecoveredValue477;
               } else {
                  ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AE_ = ((1 & 1) != 0);
                  
                  break joinrecoveredValue477;
               }
               }
               return;
            } else {
               java.lang.Object recoveredValue480 = ((java.util.Iterator)(recoveredValue249)).next();
               com.spire.presentation.packages.sprmqba recoveredValue481 = (com.spire.presentation.packages.sprmqba)((java.lang.Object)(recoveredValue480));
               com.spire.presentation.packages.sprmqba recoveredValue482 = recoveredValue481;
               com.spire.presentation.packages.sprlgca recoveredValue483 = ((com.spire.presentation.packages.sprmqba)(recoveredValue481)).spr_u2020_;
               if (recoveredValue483 == null) {
                  continue looprecoveredValue250;
               } else {
                  com.spire.presentation.packages.sprlgca recoveredValue484 = ((com.spire.presentation.packages.sprmqba)(recoveredValue482)).spr_u2020_;
                  int recoveredValue485 = ((com.spire.presentation.packages.sprlgca)(recoveredValue484)).spr_u201D_;
                  com.spire.presentation.packages.sprjaca recoveredValue486 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00AE_;
                  int recoveredValue487 = ((com.spire.presentation.packages.sprjaca)(recoveredValue486)).spr_u2031_;
                  if (recoveredValue485 != recoveredValue487) {
                     continue looprecoveredValue250;
                  } else {
                     com.spire.presentation.packages.sprnfca recoveredValue488 = ((com.spire.presentation.packages.sprmqba)(recoveredValue482)).spr_u203B_;
                     joinrecoveredValue489: {
               if (recoveredValue488 == null) {
                        
                        break joinrecoveredValue489;
                     } else {
                        com.spire.presentation.packages.sprnfca recoveredValue491 = ((com.spire.presentation.packages.sprmqba)(recoveredValue482)).spr_u203B_;
                        float recoveredValue492 = ((com.spire.presentation.packages.sprnfca)(recoveredValue491)).spr_u2031_;
                        ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00A9_ = recoveredValue492;
                        
                        break joinrecoveredValue489;
                     }
                     }
                     com.spire.presentation.packages.sprsaca recoveredValue494 = ((com.spire.presentation.packages.sprmqba)(recoveredValue482)).spr_u2022_;
                     if (recoveredValue494 == null) {
                        com.spire.presentation.charts.ChartCrossesType recoveredValue495 = com.spire.presentation.charts.ChartCrossesType.CUSTOM;
                        ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2022_ = recoveredValue495;
                        continue looprecoveredValue250;
                     } else {
                        com.spire.presentation.packages.sprnfca recoveredValue496 = ((com.spire.presentation.packages.sprmqba)(recoveredValue482)).spr_u203B_;
                        if (recoveredValue496 != null) {
                           com.spire.presentation.charts.ChartCrossesType recoveredValue497 = com.spire.presentation.charts.ChartCrossesType.CUSTOM;
                           ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2022_ = recoveredValue497;
                           continue looprecoveredValue250;
                        } else {
                           com.spire.presentation.packages.sprsaca recoveredValue498 = ((com.spire.presentation.packages.sprmqba)(recoveredValue482)).spr_u2022_;
                           com.spire.presentation.charts.ChartCrossesType recoveredValue499 = ((com.spire.presentation.packages.sprsaca)(recoveredValue498)).spr_u201D_;
                           ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2022_ = recoveredValue499;
                           ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00A9_ = java.lang.Float.intBitsToFloat(2143289344);
                           continue looprecoveredValue250;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private int spr_u00A9__u3027_() {
      com.spire.presentation.packages.sprlzia recoveredValue0 = com.spire.presentation.packages.sprlzia.spr_u25A8__u2326__uFEFF__u2014_();
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprlzia)(recoveredValue0)).toString();
      int recoveredValue2 = ((java.lang.String)(recoveredValue1)).hashCode();
      int recoveredValue3 = java.lang.Math.abs((int)(recoveredValue2));
      return (int)(recoveredValue3);
   }

   private void spr_u2504__u3027_(sprqzba axis) {
      axis.spr_u2019_ = null;
      if (!this.spr_u2339_) {
         axis.spr_u2019_ = new sprerba();
         axis.spr_u2019_.spr_u201D_ = this.spr_u21C6_;
         axis.spr_u201D_ = new sprzmba();
         axis.spr_u201D_.spr_u201D_ = this.spr_u21A1_;
      }

      axis.spr_u2020_ = null;
      if (!this.spr_u2122_) {
         axis.spr_u2020_ = new sprhsba();
         axis.spr_u2020_.spr_u2031_ = this.spr_u222E_;
      }

      axis.spr_u203C_ = new sprmhca();
      axis.spr_u203C_.spr_u203C_ = this.spr_uFE3B_;
      if (!this.spr_u232E_) {
         axis.spr_u201C_ = new sprvyba();
         axis.spr_u201C_.spr_u2031_ = false;
      }

   }

   private void spr_u2532__u3020_(com.spire.presentation.packages.sprwnba arg0, com.spire.presentation.packages.sprebca arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2018_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2031_ = null;
         boolean recoveredValue1 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00B6_;
         if ((recoveredValue1 ? 1 : 0) != 0) {
            ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u201C_ = null;
            boolean recoveredValue2 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u201D_;
            if ((recoveredValue2 ? 1 : 0) != 0) {
               boolean recoveredValue3 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232E_;
               if ((recoveredValue3 ? 1 : 0) != 0) {
                  int recoveredValue4 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                  if (recoveredValue4 < 0) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprkdca recoveredValue6 = new com.spire.presentation.packages.sprkdca();
                     ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue6;
                     com.spire.presentation.packages.sprkdca recoveredValue7 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                     int recoveredValue8 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                     ((com.spire.presentation.packages.sprkdca)(recoveredValue7)).spr_u201D_ = recoveredValue8;
                     return;
                  }
               } else {
                  com.spire.presentation.packages.sprvyba recoveredValue10 = new com.spire.presentation.packages.sprvyba();
                  ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_ = recoveredValue10;
                  com.spire.presentation.packages.sprvyba recoveredValue11 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_;
                  ((com.spire.presentation.packages.sprvyba)(recoveredValue11)).spr_u2031_ = ((0 & 1) != 0);
                  int recoveredValue12 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                  if (recoveredValue12 < 0) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprkdca recoveredValue14 = new com.spire.presentation.packages.sprkdca();
                     ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue14;
                     com.spire.presentation.packages.sprkdca recoveredValue15 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                     int recoveredValue16 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                     ((com.spire.presentation.packages.sprkdca)(recoveredValue15)).spr_u201D_ = recoveredValue16;
                     return;
                  }
               }
            } else {
               com.spire.presentation.charts.entity.ChartAxis recoveredValue17 = ((com.spire.presentation.packages.sprebca)(arg1)).spr_u2579__u3028_();
               boolean recoveredValue18 = ((com.spire.presentation.charts.entity.ChartAxis)(recoveredValue17)).hasMultiLvlLbl();
               if ((recoveredValue18 ? 1 : 0) == 0) {
                  boolean recoveredValue19 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232E_;
                  if ((recoveredValue19 ? 1 : 0) != 0) {
                     int recoveredValue20 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                     if (recoveredValue20 < 0) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprkdca recoveredValue22 = new com.spire.presentation.packages.sprkdca();
                        ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue22;
                        com.spire.presentation.packages.sprkdca recoveredValue23 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                        int recoveredValue24 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        ((com.spire.presentation.packages.sprkdca)(recoveredValue23)).spr_u201D_ = recoveredValue24;
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprvyba recoveredValue26 = new com.spire.presentation.packages.sprvyba();
                     ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_ = recoveredValue26;
                     com.spire.presentation.packages.sprvyba recoveredValue27 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_;
                     ((com.spire.presentation.packages.sprvyba)(recoveredValue27)).spr_u2031_ = ((0 & 1) != 0);
                     int recoveredValue28 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                     if (recoveredValue28 < 0) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprkdca recoveredValue30 = new com.spire.presentation.packages.sprkdca();
                        ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue30;
                        com.spire.presentation.packages.sprkdca recoveredValue31 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                        int recoveredValue32 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        ((com.spire.presentation.packages.sprkdca)(recoveredValue31)).spr_u201D_ = recoveredValue32;
                        return;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprunba recoveredValue33 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2018_;
                  if (recoveredValue33 != null) {
                     boolean recoveredValue34 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232E_;
                     if ((recoveredValue34 ? 1 : 0) != 0) {
                        int recoveredValue35 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        if (recoveredValue35 < 0) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprkdca recoveredValue37 = new com.spire.presentation.packages.sprkdca();
                           ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue37;
                           com.spire.presentation.packages.sprkdca recoveredValue38 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                           int recoveredValue39 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                           ((com.spire.presentation.packages.sprkdca)(recoveredValue38)).spr_u201D_ = recoveredValue39;
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.sprvyba recoveredValue41 = new com.spire.presentation.packages.sprvyba();
                        ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_ = recoveredValue41;
                        com.spire.presentation.packages.sprvyba recoveredValue42 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_;
                        ((com.spire.presentation.packages.sprvyba)(recoveredValue42)).spr_u2031_ = ((0 & 1) != 0);
                        int recoveredValue43 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        if (recoveredValue43 < 0) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprkdca recoveredValue45 = new com.spire.presentation.packages.sprkdca();
                           ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue45;
                           com.spire.presentation.packages.sprkdca recoveredValue46 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                           int recoveredValue47 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                           ((com.spire.presentation.packages.sprkdca)(recoveredValue46)).spr_u201D_ = recoveredValue47;
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprunba recoveredValue49 = new com.spire.presentation.packages.sprunba();
                     ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2018_ = recoveredValue49;
                     com.spire.presentation.packages.sprunba recoveredValue50 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2018_;
                     ((com.spire.presentation.packages.sprunba)(recoveredValue50)).spr_u201D_ = ((0 & 1) != 0);
                     boolean recoveredValue51 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232E_;
                     if ((recoveredValue51 ? 1 : 0) != 0) {
                        int recoveredValue52 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        if (recoveredValue52 < 0) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprkdca recoveredValue54 = new com.spire.presentation.packages.sprkdca();
                           ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue54;
                           com.spire.presentation.packages.sprkdca recoveredValue55 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                           int recoveredValue56 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                           ((com.spire.presentation.packages.sprkdca)(recoveredValue55)).spr_u201D_ = recoveredValue56;
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.sprvyba recoveredValue58 = new com.spire.presentation.packages.sprvyba();
                        ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_ = recoveredValue58;
                        com.spire.presentation.packages.sprvyba recoveredValue59 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_;
                        ((com.spire.presentation.packages.sprvyba)(recoveredValue59)).spr_u2031_ = ((0 & 1) != 0);
                        int recoveredValue60 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        if (recoveredValue60 < 0) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprkdca recoveredValue62 = new com.spire.presentation.packages.sprkdca();
                           ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue62;
                           com.spire.presentation.packages.sprkdca recoveredValue63 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                           int recoveredValue64 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                           ((com.spire.presentation.packages.sprkdca)(recoveredValue63)).spr_u201D_ = recoveredValue64;
                           return;
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprorba recoveredValue66 = new com.spire.presentation.packages.sprorba();
            ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u201C_ = recoveredValue66;
            com.spire.presentation.packages.sprorba recoveredValue67 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u201C_;
            int recoveredValue68 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232B_;
            ((com.spire.presentation.packages.sprorba)(recoveredValue67)).spr_u201D_ = recoveredValue68;
            boolean recoveredValue69 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u201D_;
            if ((recoveredValue69 ? 1 : 0) != 0) {
               boolean recoveredValue70 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232E_;
               if ((recoveredValue70 ? 1 : 0) != 0) {
                  int recoveredValue71 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                  if (recoveredValue71 < 0) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprkdca recoveredValue73 = new com.spire.presentation.packages.sprkdca();
                     ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue73;
                     com.spire.presentation.packages.sprkdca recoveredValue74 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                     int recoveredValue75 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                     ((com.spire.presentation.packages.sprkdca)(recoveredValue74)).spr_u201D_ = recoveredValue75;
                     return;
                  }
               } else {
                  com.spire.presentation.packages.sprvyba recoveredValue77 = new com.spire.presentation.packages.sprvyba();
                  ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_ = recoveredValue77;
                  com.spire.presentation.packages.sprvyba recoveredValue78 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_;
                  ((com.spire.presentation.packages.sprvyba)(recoveredValue78)).spr_u2031_ = ((0 & 1) != 0);
                  int recoveredValue79 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                  if (recoveredValue79 < 0) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprkdca recoveredValue81 = new com.spire.presentation.packages.sprkdca();
                     ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue81;
                     com.spire.presentation.packages.sprkdca recoveredValue82 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                     int recoveredValue83 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                     ((com.spire.presentation.packages.sprkdca)(recoveredValue82)).spr_u201D_ = recoveredValue83;
                     return;
                  }
               }
            } else {
               com.spire.presentation.charts.entity.ChartAxis recoveredValue84 = ((com.spire.presentation.packages.sprebca)(arg1)).spr_u2579__u3028_();
               boolean recoveredValue85 = ((com.spire.presentation.charts.entity.ChartAxis)(recoveredValue84)).hasMultiLvlLbl();
               if ((recoveredValue85 ? 1 : 0) == 0) {
                  boolean recoveredValue86 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232E_;
                  if ((recoveredValue86 ? 1 : 0) != 0) {
                     int recoveredValue87 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                     if (recoveredValue87 < 0) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprkdca recoveredValue89 = new com.spire.presentation.packages.sprkdca();
                        ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue89;
                        com.spire.presentation.packages.sprkdca recoveredValue90 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                        int recoveredValue91 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        ((com.spire.presentation.packages.sprkdca)(recoveredValue90)).spr_u201D_ = recoveredValue91;
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprvyba recoveredValue93 = new com.spire.presentation.packages.sprvyba();
                     ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_ = recoveredValue93;
                     com.spire.presentation.packages.sprvyba recoveredValue94 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_;
                     ((com.spire.presentation.packages.sprvyba)(recoveredValue94)).spr_u2031_ = ((0 & 1) != 0);
                     int recoveredValue95 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                     if (recoveredValue95 < 0) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprkdca recoveredValue97 = new com.spire.presentation.packages.sprkdca();
                        ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue97;
                        com.spire.presentation.packages.sprkdca recoveredValue98 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                        int recoveredValue99 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        ((com.spire.presentation.packages.sprkdca)(recoveredValue98)).spr_u201D_ = recoveredValue99;
                        return;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprunba recoveredValue100 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2018_;
                  if (recoveredValue100 != null) {
                     boolean recoveredValue101 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232E_;
                     if ((recoveredValue101 ? 1 : 0) != 0) {
                        int recoveredValue102 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        if (recoveredValue102 < 0) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprkdca recoveredValue104 = new com.spire.presentation.packages.sprkdca();
                           ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue104;
                           com.spire.presentation.packages.sprkdca recoveredValue105 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                           int recoveredValue106 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                           ((com.spire.presentation.packages.sprkdca)(recoveredValue105)).spr_u201D_ = recoveredValue106;
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.sprvyba recoveredValue108 = new com.spire.presentation.packages.sprvyba();
                        ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_ = recoveredValue108;
                        com.spire.presentation.packages.sprvyba recoveredValue109 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_;
                        ((com.spire.presentation.packages.sprvyba)(recoveredValue109)).spr_u2031_ = ((0 & 1) != 0);
                        int recoveredValue110 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        if (recoveredValue110 < 0) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprkdca recoveredValue112 = new com.spire.presentation.packages.sprkdca();
                           ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue112;
                           com.spire.presentation.packages.sprkdca recoveredValue113 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                           int recoveredValue114 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                           ((com.spire.presentation.packages.sprkdca)(recoveredValue113)).spr_u201D_ = recoveredValue114;
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprunba recoveredValue116 = new com.spire.presentation.packages.sprunba();
                     ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2018_ = recoveredValue116;
                     com.spire.presentation.packages.sprunba recoveredValue117 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2018_;
                     ((com.spire.presentation.packages.sprunba)(recoveredValue117)).spr_u201D_ = ((0 & 1) != 0);
                     boolean recoveredValue118 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232E_;
                     if ((recoveredValue118 ? 1 : 0) != 0) {
                        int recoveredValue119 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        if (recoveredValue119 < 0) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprkdca recoveredValue121 = new com.spire.presentation.packages.sprkdca();
                           ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue121;
                           com.spire.presentation.packages.sprkdca recoveredValue122 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                           int recoveredValue123 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                           ((com.spire.presentation.packages.sprkdca)(recoveredValue122)).spr_u201D_ = recoveredValue123;
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.sprvyba recoveredValue125 = new com.spire.presentation.packages.sprvyba();
                        ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_ = recoveredValue125;
                        com.spire.presentation.packages.sprvyba recoveredValue126 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_;
                        ((com.spire.presentation.packages.sprvyba)(recoveredValue126)).spr_u2031_ = ((0 & 1) != 0);
                        int recoveredValue127 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        if (recoveredValue127 < 0) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprkdca recoveredValue129 = new com.spire.presentation.packages.sprkdca();
                           ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue129;
                           com.spire.presentation.packages.sprkdca recoveredValue130 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                           int recoveredValue131 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                           ((com.spire.presentation.packages.sprkdca)(recoveredValue130)).spr_u201D_ = recoveredValue131;
                           return;
                        }
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprqoba recoveredValue133 = new com.spire.presentation.packages.sprqoba();
         ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2031_ = recoveredValue133;
         com.spire.presentation.packages.sprqoba recoveredValue134 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2031_;
         long recoveredValue135 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2023_;
         long recoveredValue136 = (recoveredValue135 & 4294967295L);
         int recoveredValue137 = (int)(recoveredValue136);
         ((com.spire.presentation.packages.sprqoba)(recoveredValue134)).spr_u201D_ = recoveredValue137;
         boolean recoveredValue138 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00B6_;
         if ((recoveredValue138 ? 1 : 0) != 0) {
            ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u201C_ = null;
            boolean recoveredValue139 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u201D_;
            if ((recoveredValue139 ? 1 : 0) != 0) {
               boolean recoveredValue140 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232E_;
               if ((recoveredValue140 ? 1 : 0) != 0) {
                  int recoveredValue141 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                  if (recoveredValue141 < 0) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprkdca recoveredValue143 = new com.spire.presentation.packages.sprkdca();
                     ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue143;
                     com.spire.presentation.packages.sprkdca recoveredValue144 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                     int recoveredValue145 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                     ((com.spire.presentation.packages.sprkdca)(recoveredValue144)).spr_u201D_ = recoveredValue145;
                     return;
                  }
               } else {
                  com.spire.presentation.packages.sprvyba recoveredValue147 = new com.spire.presentation.packages.sprvyba();
                  ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_ = recoveredValue147;
                  com.spire.presentation.packages.sprvyba recoveredValue148 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_;
                  ((com.spire.presentation.packages.sprvyba)(recoveredValue148)).spr_u2031_ = ((0 & 1) != 0);
                  int recoveredValue149 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                  if (recoveredValue149 < 0) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprkdca recoveredValue151 = new com.spire.presentation.packages.sprkdca();
                     ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue151;
                     com.spire.presentation.packages.sprkdca recoveredValue152 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                     int recoveredValue153 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                     ((com.spire.presentation.packages.sprkdca)(recoveredValue152)).spr_u201D_ = recoveredValue153;
                     return;
                  }
               }
            } else {
               com.spire.presentation.charts.entity.ChartAxis recoveredValue154 = ((com.spire.presentation.packages.sprebca)(arg1)).spr_u2579__u3028_();
               boolean recoveredValue155 = ((com.spire.presentation.charts.entity.ChartAxis)(recoveredValue154)).hasMultiLvlLbl();
               if ((recoveredValue155 ? 1 : 0) == 0) {
                  boolean recoveredValue156 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232E_;
                  if ((recoveredValue156 ? 1 : 0) != 0) {
                     int recoveredValue157 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                     if (recoveredValue157 < 0) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprkdca recoveredValue159 = new com.spire.presentation.packages.sprkdca();
                        ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue159;
                        com.spire.presentation.packages.sprkdca recoveredValue160 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                        int recoveredValue161 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        ((com.spire.presentation.packages.sprkdca)(recoveredValue160)).spr_u201D_ = recoveredValue161;
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprvyba recoveredValue163 = new com.spire.presentation.packages.sprvyba();
                     ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_ = recoveredValue163;
                     com.spire.presentation.packages.sprvyba recoveredValue164 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_;
                     ((com.spire.presentation.packages.sprvyba)(recoveredValue164)).spr_u2031_ = ((0 & 1) != 0);
                     int recoveredValue165 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                     if (recoveredValue165 < 0) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprkdca recoveredValue167 = new com.spire.presentation.packages.sprkdca();
                        ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue167;
                        com.spire.presentation.packages.sprkdca recoveredValue168 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                        int recoveredValue169 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        ((com.spire.presentation.packages.sprkdca)(recoveredValue168)).spr_u201D_ = recoveredValue169;
                        return;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprunba recoveredValue170 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2018_;
                  if (recoveredValue170 != null) {
                     boolean recoveredValue171 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232E_;
                     if ((recoveredValue171 ? 1 : 0) != 0) {
                        int recoveredValue172 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        if (recoveredValue172 < 0) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprkdca recoveredValue174 = new com.spire.presentation.packages.sprkdca();
                           ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue174;
                           com.spire.presentation.packages.sprkdca recoveredValue175 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                           int recoveredValue176 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                           ((com.spire.presentation.packages.sprkdca)(recoveredValue175)).spr_u201D_ = recoveredValue176;
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.sprvyba recoveredValue178 = new com.spire.presentation.packages.sprvyba();
                        ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_ = recoveredValue178;
                        com.spire.presentation.packages.sprvyba recoveredValue179 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_;
                        ((com.spire.presentation.packages.sprvyba)(recoveredValue179)).spr_u2031_ = ((0 & 1) != 0);
                        int recoveredValue180 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        if (recoveredValue180 < 0) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprkdca recoveredValue182 = new com.spire.presentation.packages.sprkdca();
                           ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue182;
                           com.spire.presentation.packages.sprkdca recoveredValue183 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                           int recoveredValue184 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                           ((com.spire.presentation.packages.sprkdca)(recoveredValue183)).spr_u201D_ = recoveredValue184;
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprunba recoveredValue186 = new com.spire.presentation.packages.sprunba();
                     ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2018_ = recoveredValue186;
                     com.spire.presentation.packages.sprunba recoveredValue187 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2018_;
                     ((com.spire.presentation.packages.sprunba)(recoveredValue187)).spr_u201D_ = ((0 & 1) != 0);
                     boolean recoveredValue188 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232E_;
                     if ((recoveredValue188 ? 1 : 0) != 0) {
                        int recoveredValue189 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        if (recoveredValue189 < 0) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprkdca recoveredValue191 = new com.spire.presentation.packages.sprkdca();
                           ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue191;
                           com.spire.presentation.packages.sprkdca recoveredValue192 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                           int recoveredValue193 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                           ((com.spire.presentation.packages.sprkdca)(recoveredValue192)).spr_u201D_ = recoveredValue193;
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.sprvyba recoveredValue195 = new com.spire.presentation.packages.sprvyba();
                        ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_ = recoveredValue195;
                        com.spire.presentation.packages.sprvyba recoveredValue196 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_;
                        ((com.spire.presentation.packages.sprvyba)(recoveredValue196)).spr_u2031_ = ((0 & 1) != 0);
                        int recoveredValue197 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        if (recoveredValue197 < 0) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprkdca recoveredValue199 = new com.spire.presentation.packages.sprkdca();
                           ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue199;
                           com.spire.presentation.packages.sprkdca recoveredValue200 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                           int recoveredValue201 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                           ((com.spire.presentation.packages.sprkdca)(recoveredValue200)).spr_u201D_ = recoveredValue201;
                           return;
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprorba recoveredValue203 = new com.spire.presentation.packages.sprorba();
            ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u201C_ = recoveredValue203;
            com.spire.presentation.packages.sprorba recoveredValue204 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u201C_;
            int recoveredValue205 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232B_;
            ((com.spire.presentation.packages.sprorba)(recoveredValue204)).spr_u201D_ = recoveredValue205;
            boolean recoveredValue206 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u201D_;
            if ((recoveredValue206 ? 1 : 0) != 0) {
               boolean recoveredValue207 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232E_;
               if ((recoveredValue207 ? 1 : 0) != 0) {
                  int recoveredValue208 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                  if (recoveredValue208 < 0) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprkdca recoveredValue210 = new com.spire.presentation.packages.sprkdca();
                     ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue210;
                     com.spire.presentation.packages.sprkdca recoveredValue211 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                     int recoveredValue212 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                     ((com.spire.presentation.packages.sprkdca)(recoveredValue211)).spr_u201D_ = recoveredValue212;
                     return;
                  }
               } else {
                  com.spire.presentation.packages.sprvyba recoveredValue214 = new com.spire.presentation.packages.sprvyba();
                  ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_ = recoveredValue214;
                  com.spire.presentation.packages.sprvyba recoveredValue215 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_;
                  ((com.spire.presentation.packages.sprvyba)(recoveredValue215)).spr_u2031_ = ((0 & 1) != 0);
                  int recoveredValue216 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                  if (recoveredValue216 < 0) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprkdca recoveredValue218 = new com.spire.presentation.packages.sprkdca();
                     ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue218;
                     com.spire.presentation.packages.sprkdca recoveredValue219 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                     int recoveredValue220 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                     ((com.spire.presentation.packages.sprkdca)(recoveredValue219)).spr_u201D_ = recoveredValue220;
                     return;
                  }
               }
            } else {
               com.spire.presentation.charts.entity.ChartAxis recoveredValue221 = ((com.spire.presentation.packages.sprebca)(arg1)).spr_u2579__u3028_();
               boolean recoveredValue222 = ((com.spire.presentation.charts.entity.ChartAxis)(recoveredValue221)).hasMultiLvlLbl();
               if ((recoveredValue222 ? 1 : 0) == 0) {
                  boolean recoveredValue223 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232E_;
                  if ((recoveredValue223 ? 1 : 0) != 0) {
                     int recoveredValue224 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                     if (recoveredValue224 < 0) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprkdca recoveredValue226 = new com.spire.presentation.packages.sprkdca();
                        ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue226;
                        com.spire.presentation.packages.sprkdca recoveredValue227 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                        int recoveredValue228 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        ((com.spire.presentation.packages.sprkdca)(recoveredValue227)).spr_u201D_ = recoveredValue228;
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprvyba recoveredValue230 = new com.spire.presentation.packages.sprvyba();
                     ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_ = recoveredValue230;
                     com.spire.presentation.packages.sprvyba recoveredValue231 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_;
                     ((com.spire.presentation.packages.sprvyba)(recoveredValue231)).spr_u2031_ = ((0 & 1) != 0);
                     int recoveredValue232 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                     if (recoveredValue232 < 0) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprkdca recoveredValue234 = new com.spire.presentation.packages.sprkdca();
                        ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue234;
                        com.spire.presentation.packages.sprkdca recoveredValue235 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                        int recoveredValue236 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        ((com.spire.presentation.packages.sprkdca)(recoveredValue235)).spr_u201D_ = recoveredValue236;
                        return;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprunba recoveredValue237 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2018_;
                  if (recoveredValue237 != null) {
                     boolean recoveredValue238 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232E_;
                     if ((recoveredValue238 ? 1 : 0) != 0) {
                        int recoveredValue239 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        if (recoveredValue239 < 0) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprkdca recoveredValue241 = new com.spire.presentation.packages.sprkdca();
                           ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue241;
                           com.spire.presentation.packages.sprkdca recoveredValue242 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                           int recoveredValue243 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                           ((com.spire.presentation.packages.sprkdca)(recoveredValue242)).spr_u201D_ = recoveredValue243;
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.sprvyba recoveredValue245 = new com.spire.presentation.packages.sprvyba();
                        ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_ = recoveredValue245;
                        com.spire.presentation.packages.sprvyba recoveredValue246 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_;
                        ((com.spire.presentation.packages.sprvyba)(recoveredValue246)).spr_u2031_ = ((0 & 1) != 0);
                        int recoveredValue247 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        if (recoveredValue247 < 0) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprkdca recoveredValue249 = new com.spire.presentation.packages.sprkdca();
                           ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue249;
                           com.spire.presentation.packages.sprkdca recoveredValue250 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                           int recoveredValue251 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                           ((com.spire.presentation.packages.sprkdca)(recoveredValue250)).spr_u201D_ = recoveredValue251;
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprunba recoveredValue253 = new com.spire.presentation.packages.sprunba();
                     ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2018_ = recoveredValue253;
                     com.spire.presentation.packages.sprunba recoveredValue254 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2018_;
                     ((com.spire.presentation.packages.sprunba)(recoveredValue254)).spr_u201D_ = ((0 & 1) != 0);
                     boolean recoveredValue255 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232E_;
                     if ((recoveredValue255 ? 1 : 0) != 0) {
                        int recoveredValue256 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        if (recoveredValue256 < 0) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprkdca recoveredValue258 = new com.spire.presentation.packages.sprkdca();
                           ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue258;
                           com.spire.presentation.packages.sprkdca recoveredValue259 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                           int recoveredValue260 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                           ((com.spire.presentation.packages.sprkdca)(recoveredValue259)).spr_u201D_ = recoveredValue260;
                           return;
                        }
                     } else {
                        com.spire.presentation.packages.sprvyba recoveredValue262 = new com.spire.presentation.packages.sprvyba();
                        ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_ = recoveredValue262;
                        com.spire.presentation.packages.sprvyba recoveredValue263 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u203C_;
                        ((com.spire.presentation.packages.sprvyba)(recoveredValue263)).spr_u2031_ = ((0 & 1) != 0);
                        int recoveredValue264 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                        if (recoveredValue264 < 0) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprkdca recoveredValue266 = new com.spire.presentation.packages.sprkdca();
                           ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_ = recoveredValue266;
                           com.spire.presentation.packages.sprkdca recoveredValue267 = ((com.spire.presentation.packages.sprwnba)(arg0)).spr_u2026_;
                           int recoveredValue268 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2247_;
                           ((com.spire.presentation.packages.sprkdca)(recoveredValue267)).spr_u201D_ = recoveredValue268;
                           return;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u2512__u3020_(com.spire.presentation.packages.spravba arg0, com.spire.presentation.packages.sprebca arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2018_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         ((com.spire.presentation.packages.spravba)(arg0)).spr_u201D_ = null;
         return;
      } else {
         com.spire.presentation.packages.sprqoba recoveredValue2 = new com.spire.presentation.packages.sprqoba();
         ((com.spire.presentation.packages.spravba)(arg0)).spr_u201D_ = recoveredValue2;
         com.spire.presentation.packages.sprqoba recoveredValue3 = ((com.spire.presentation.packages.spravba)(arg0)).spr_u201D_;
         long recoveredValue4 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2023_;
         long recoveredValue5 = (recoveredValue4 & 4294967295L);
         int recoveredValue6 = (int)(recoveredValue5);
         ((com.spire.presentation.packages.sprqoba)(recoveredValue3)).spr_u201D_ = recoveredValue6;
         return;
      }
   }

   private void spr_u00A7__u3027_(com.spire.presentation.packages.sprytba arg0, com.spire.presentation.packages.sprebca arg1) {
      com.spire.presentation.charts.ChartDisplayUnitType recoveredValue0 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u203C_;
      com.spire.presentation.charts.ChartDisplayUnitType recoveredValue1 = com.spire.presentation.charts.ChartDisplayUnitType.NONE;
      if (((java.lang.Object)(recoveredValue0)) == ((java.lang.Object)(recoveredValue1))) {
         boolean recoveredValue2 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2339_;
         if ((recoveredValue2 ? 1 : 0) != 0) {
            boolean recoveredValue3 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2122_;
            if ((recoveredValue3 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprlzba recoveredValue4 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
               if (recoveredValue4 == null) {
                  return;
               } else {
                  com.spire.presentation.packages.sprlzba recoveredValue5 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                  int recoveredValue6 = ((com.spire.presentation.packages.sprlzba)(recoveredValue5)).spr_u203C_;
                  com.spire.presentation.charts.CrossBetweenType recoveredValue7 = com.spire.presentation.charts.CrossBetweenType.NONE;
                  int recoveredValue8 = ((com.spire.presentation.charts.CrossBetweenType)(recoveredValue7)).getValue();
                  if (recoveredValue6 == recoveredValue8) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprlzba recoveredValue9 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                     ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2026_ = recoveredValue9;
                     return;
                  }
               }
            } else {
               com.spire.presentation.packages.sprxpba recoveredValue11 = new com.spire.presentation.packages.sprxpba();
               ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2031_ = recoveredValue11;
               com.spire.presentation.packages.sprxpba recoveredValue12 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2031_;
               float recoveredValue13 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u203B_;
               ((com.spire.presentation.packages.sprxpba)(recoveredValue12)).spr_u201D_ = recoveredValue13;
               com.spire.presentation.packages.sprlzba recoveredValue14 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
               if (recoveredValue14 == null) {
                  return;
               } else {
                  com.spire.presentation.packages.sprlzba recoveredValue15 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                  int recoveredValue16 = ((com.spire.presentation.packages.sprlzba)(recoveredValue15)).spr_u203C_;
                  com.spire.presentation.charts.CrossBetweenType recoveredValue17 = com.spire.presentation.charts.CrossBetweenType.NONE;
                  int recoveredValue18 = ((com.spire.presentation.charts.CrossBetweenType)(recoveredValue17)).getValue();
                  if (recoveredValue16 == recoveredValue18) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprlzba recoveredValue19 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                     ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2026_ = recoveredValue19;
                     return;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprzmba recoveredValue21 = new com.spire.presentation.packages.sprzmba();
            ((com.spire.presentation.packages.sprytba)(arg0)).spr_u203C_ = recoveredValue21;
            com.spire.presentation.packages.sprzmba recoveredValue22 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u203C_;
            float recoveredValue23 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u21A1_;
            ((com.spire.presentation.packages.sprzmba)(recoveredValue22)).spr_u201D_ = recoveredValue23;
            boolean recoveredValue24 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2122_;
            if ((recoveredValue24 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprlzba recoveredValue25 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
               if (recoveredValue25 == null) {
                  return;
               } else {
                  com.spire.presentation.packages.sprlzba recoveredValue26 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                  int recoveredValue27 = ((com.spire.presentation.packages.sprlzba)(recoveredValue26)).spr_u203C_;
                  com.spire.presentation.charts.CrossBetweenType recoveredValue28 = com.spire.presentation.charts.CrossBetweenType.NONE;
                  int recoveredValue29 = ((com.spire.presentation.charts.CrossBetweenType)(recoveredValue28)).getValue();
                  if (recoveredValue27 == recoveredValue29) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprlzba recoveredValue30 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                     ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2026_ = recoveredValue30;
                     return;
                  }
               }
            } else {
               com.spire.presentation.packages.sprxpba recoveredValue32 = new com.spire.presentation.packages.sprxpba();
               ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2031_ = recoveredValue32;
               com.spire.presentation.packages.sprxpba recoveredValue33 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2031_;
               float recoveredValue34 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u203B_;
               ((com.spire.presentation.packages.sprxpba)(recoveredValue33)).spr_u201D_ = recoveredValue34;
               com.spire.presentation.packages.sprlzba recoveredValue35 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
               if (recoveredValue35 == null) {
                  return;
               } else {
                  com.spire.presentation.packages.sprlzba recoveredValue36 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                  int recoveredValue37 = ((com.spire.presentation.packages.sprlzba)(recoveredValue36)).spr_u203C_;
                  com.spire.presentation.charts.CrossBetweenType recoveredValue38 = com.spire.presentation.charts.CrossBetweenType.NONE;
                  int recoveredValue39 = ((com.spire.presentation.charts.CrossBetweenType)(recoveredValue38)).getValue();
                  if (recoveredValue37 == recoveredValue39) {
                     return;
                  } else {
                     com.spire.presentation.packages.sprlzba recoveredValue40 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                     ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2026_ = recoveredValue40;
                     return;
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprmcca recoveredValue41 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2018_;
         if (recoveredValue41 != null) {
            com.spire.presentation.packages.sprmcca recoveredValue42 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2018_;
            com.spire.presentation.packages.sprkyba recoveredValue43 = ((com.spire.presentation.packages.sprmcca)(recoveredValue42)).spr_u2018_;
            if (recoveredValue43 != null) {
               com.spire.presentation.packages.sprmcca recoveredValue44 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2018_;
               com.spire.presentation.packages.sprkyba recoveredValue45 = ((com.spire.presentation.packages.sprmcca)(recoveredValue44)).spr_u2018_;
               com.spire.presentation.charts.ChartDisplayUnitType recoveredValue46 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprkyba)(recoveredValue45)).spr_u201D_ = recoveredValue46;
               boolean recoveredValue47 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2339_;
               if ((recoveredValue47 ? 1 : 0) != 0) {
                  boolean recoveredValue48 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2122_;
                  if ((recoveredValue48 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprlzba recoveredValue49 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                     if (recoveredValue49 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprlzba recoveredValue50 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                        int recoveredValue51 = ((com.spire.presentation.packages.sprlzba)(recoveredValue50)).spr_u203C_;
                        com.spire.presentation.charts.CrossBetweenType recoveredValue52 = com.spire.presentation.charts.CrossBetweenType.NONE;
                        int recoveredValue53 = ((com.spire.presentation.charts.CrossBetweenType)(recoveredValue52)).getValue();
                        if (recoveredValue51 == recoveredValue53) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprlzba recoveredValue54 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                           ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2026_ = recoveredValue54;
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprxpba recoveredValue56 = new com.spire.presentation.packages.sprxpba();
                     ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2031_ = recoveredValue56;
                     com.spire.presentation.packages.sprxpba recoveredValue57 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2031_;
                     float recoveredValue58 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u203B_;
                     ((com.spire.presentation.packages.sprxpba)(recoveredValue57)).spr_u201D_ = recoveredValue58;
                     com.spire.presentation.packages.sprlzba recoveredValue59 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                     if (recoveredValue59 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprlzba recoveredValue60 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                        int recoveredValue61 = ((com.spire.presentation.packages.sprlzba)(recoveredValue60)).spr_u203C_;
                        com.spire.presentation.charts.CrossBetweenType recoveredValue62 = com.spire.presentation.charts.CrossBetweenType.NONE;
                        int recoveredValue63 = ((com.spire.presentation.charts.CrossBetweenType)(recoveredValue62)).getValue();
                        if (recoveredValue61 == recoveredValue63) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprlzba recoveredValue64 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                           ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2026_ = recoveredValue64;
                           return;
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprzmba recoveredValue66 = new com.spire.presentation.packages.sprzmba();
                  ((com.spire.presentation.packages.sprytba)(arg0)).spr_u203C_ = recoveredValue66;
                  com.spire.presentation.packages.sprzmba recoveredValue67 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u203C_;
                  float recoveredValue68 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u21A1_;
                  ((com.spire.presentation.packages.sprzmba)(recoveredValue67)).spr_u201D_ = recoveredValue68;
                  boolean recoveredValue69 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2122_;
                  if ((recoveredValue69 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprlzba recoveredValue70 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                     if (recoveredValue70 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprlzba recoveredValue71 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                        int recoveredValue72 = ((com.spire.presentation.packages.sprlzba)(recoveredValue71)).spr_u203C_;
                        com.spire.presentation.charts.CrossBetweenType recoveredValue73 = com.spire.presentation.charts.CrossBetweenType.NONE;
                        int recoveredValue74 = ((com.spire.presentation.charts.CrossBetweenType)(recoveredValue73)).getValue();
                        if (recoveredValue72 == recoveredValue74) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprlzba recoveredValue75 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                           ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2026_ = recoveredValue75;
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprxpba recoveredValue77 = new com.spire.presentation.packages.sprxpba();
                     ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2031_ = recoveredValue77;
                     com.spire.presentation.packages.sprxpba recoveredValue78 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2031_;
                     float recoveredValue79 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u203B_;
                     ((com.spire.presentation.packages.sprxpba)(recoveredValue78)).spr_u201D_ = recoveredValue79;
                     com.spire.presentation.packages.sprlzba recoveredValue80 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                     if (recoveredValue80 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprlzba recoveredValue81 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                        int recoveredValue82 = ((com.spire.presentation.packages.sprlzba)(recoveredValue81)).spr_u203C_;
                        com.spire.presentation.charts.CrossBetweenType recoveredValue83 = com.spire.presentation.charts.CrossBetweenType.NONE;
                        int recoveredValue84 = ((com.spire.presentation.charts.CrossBetweenType)(recoveredValue83)).getValue();
                        if (recoveredValue82 == recoveredValue84) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprlzba recoveredValue85 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                           ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2026_ = recoveredValue85;
                           return;
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprmcca recoveredValue86 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2018_;
               com.spire.presentation.packages.sprkyba recoveredValue88 = new com.spire.presentation.packages.sprkyba();
               ((com.spire.presentation.packages.sprmcca)(recoveredValue86)).spr_u2018_ = recoveredValue88;
               com.spire.presentation.packages.sprmcca recoveredValue89 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2018_;
               com.spire.presentation.packages.sprkyba recoveredValue90 = ((com.spire.presentation.packages.sprmcca)(recoveredValue89)).spr_u2018_;
               com.spire.presentation.charts.ChartDisplayUnitType recoveredValue91 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprkyba)(recoveredValue90)).spr_u201D_ = recoveredValue91;
               boolean recoveredValue92 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2339_;
               if ((recoveredValue92 ? 1 : 0) != 0) {
                  boolean recoveredValue93 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2122_;
                  if ((recoveredValue93 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprlzba recoveredValue94 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                     if (recoveredValue94 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprlzba recoveredValue95 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                        int recoveredValue96 = ((com.spire.presentation.packages.sprlzba)(recoveredValue95)).spr_u203C_;
                        com.spire.presentation.charts.CrossBetweenType recoveredValue97 = com.spire.presentation.charts.CrossBetweenType.NONE;
                        int recoveredValue98 = ((com.spire.presentation.charts.CrossBetweenType)(recoveredValue97)).getValue();
                        if (recoveredValue96 == recoveredValue98) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprlzba recoveredValue99 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                           ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2026_ = recoveredValue99;
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprxpba recoveredValue101 = new com.spire.presentation.packages.sprxpba();
                     ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2031_ = recoveredValue101;
                     com.spire.presentation.packages.sprxpba recoveredValue102 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2031_;
                     float recoveredValue103 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u203B_;
                     ((com.spire.presentation.packages.sprxpba)(recoveredValue102)).spr_u201D_ = recoveredValue103;
                     com.spire.presentation.packages.sprlzba recoveredValue104 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                     if (recoveredValue104 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprlzba recoveredValue105 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                        int recoveredValue106 = ((com.spire.presentation.packages.sprlzba)(recoveredValue105)).spr_u203C_;
                        com.spire.presentation.charts.CrossBetweenType recoveredValue107 = com.spire.presentation.charts.CrossBetweenType.NONE;
                        int recoveredValue108 = ((com.spire.presentation.charts.CrossBetweenType)(recoveredValue107)).getValue();
                        if (recoveredValue106 == recoveredValue108) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprlzba recoveredValue109 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                           ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2026_ = recoveredValue109;
                           return;
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprzmba recoveredValue111 = new com.spire.presentation.packages.sprzmba();
                  ((com.spire.presentation.packages.sprytba)(arg0)).spr_u203C_ = recoveredValue111;
                  com.spire.presentation.packages.sprzmba recoveredValue112 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u203C_;
                  float recoveredValue113 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u21A1_;
                  ((com.spire.presentation.packages.sprzmba)(recoveredValue112)).spr_u201D_ = recoveredValue113;
                  boolean recoveredValue114 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2122_;
                  if ((recoveredValue114 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprlzba recoveredValue115 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                     if (recoveredValue115 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprlzba recoveredValue116 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                        int recoveredValue117 = ((com.spire.presentation.packages.sprlzba)(recoveredValue116)).spr_u203C_;
                        com.spire.presentation.charts.CrossBetweenType recoveredValue118 = com.spire.presentation.charts.CrossBetweenType.NONE;
                        int recoveredValue119 = ((com.spire.presentation.charts.CrossBetweenType)(recoveredValue118)).getValue();
                        if (recoveredValue117 == recoveredValue119) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprlzba recoveredValue120 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                           ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2026_ = recoveredValue120;
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprxpba recoveredValue122 = new com.spire.presentation.packages.sprxpba();
                     ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2031_ = recoveredValue122;
                     com.spire.presentation.packages.sprxpba recoveredValue123 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2031_;
                     float recoveredValue124 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u203B_;
                     ((com.spire.presentation.packages.sprxpba)(recoveredValue123)).spr_u201D_ = recoveredValue124;
                     com.spire.presentation.packages.sprlzba recoveredValue125 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                     if (recoveredValue125 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprlzba recoveredValue126 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                        int recoveredValue127 = ((com.spire.presentation.packages.sprlzba)(recoveredValue126)).spr_u203C_;
                        com.spire.presentation.charts.CrossBetweenType recoveredValue128 = com.spire.presentation.charts.CrossBetweenType.NONE;
                        int recoveredValue129 = ((com.spire.presentation.charts.CrossBetweenType)(recoveredValue128)).getValue();
                        if (recoveredValue127 == recoveredValue129) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprlzba recoveredValue130 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                           ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2026_ = recoveredValue130;
                           return;
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprmcca recoveredValue132 = new com.spire.presentation.packages.sprmcca();
            ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2018_ = recoveredValue132;
            com.spire.presentation.packages.sprmcca recoveredValue133 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2018_;
            com.spire.presentation.packages.sprkyba recoveredValue134 = ((com.spire.presentation.packages.sprmcca)(recoveredValue133)).spr_u2018_;
            if (recoveredValue134 != null) {
               com.spire.presentation.packages.sprmcca recoveredValue135 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2018_;
               com.spire.presentation.packages.sprkyba recoveredValue136 = ((com.spire.presentation.packages.sprmcca)(recoveredValue135)).spr_u2018_;
               com.spire.presentation.charts.ChartDisplayUnitType recoveredValue137 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprkyba)(recoveredValue136)).spr_u201D_ = recoveredValue137;
               boolean recoveredValue138 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2339_;
               if ((recoveredValue138 ? 1 : 0) != 0) {
                  boolean recoveredValue139 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2122_;
                  if ((recoveredValue139 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprlzba recoveredValue140 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                     if (recoveredValue140 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprlzba recoveredValue141 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                        int recoveredValue142 = ((com.spire.presentation.packages.sprlzba)(recoveredValue141)).spr_u203C_;
                        com.spire.presentation.charts.CrossBetweenType recoveredValue143 = com.spire.presentation.charts.CrossBetweenType.NONE;
                        int recoveredValue144 = ((com.spire.presentation.charts.CrossBetweenType)(recoveredValue143)).getValue();
                        if (recoveredValue142 == recoveredValue144) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprlzba recoveredValue145 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                           ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2026_ = recoveredValue145;
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprxpba recoveredValue147 = new com.spire.presentation.packages.sprxpba();
                     ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2031_ = recoveredValue147;
                     com.spire.presentation.packages.sprxpba recoveredValue148 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2031_;
                     float recoveredValue149 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u203B_;
                     ((com.spire.presentation.packages.sprxpba)(recoveredValue148)).spr_u201D_ = recoveredValue149;
                     com.spire.presentation.packages.sprlzba recoveredValue150 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                     if (recoveredValue150 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprlzba recoveredValue151 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                        int recoveredValue152 = ((com.spire.presentation.packages.sprlzba)(recoveredValue151)).spr_u203C_;
                        com.spire.presentation.charts.CrossBetweenType recoveredValue153 = com.spire.presentation.charts.CrossBetweenType.NONE;
                        int recoveredValue154 = ((com.spire.presentation.charts.CrossBetweenType)(recoveredValue153)).getValue();
                        if (recoveredValue152 == recoveredValue154) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprlzba recoveredValue155 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                           ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2026_ = recoveredValue155;
                           return;
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprzmba recoveredValue157 = new com.spire.presentation.packages.sprzmba();
                  ((com.spire.presentation.packages.sprytba)(arg0)).spr_u203C_ = recoveredValue157;
                  com.spire.presentation.packages.sprzmba recoveredValue158 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u203C_;
                  float recoveredValue159 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u21A1_;
                  ((com.spire.presentation.packages.sprzmba)(recoveredValue158)).spr_u201D_ = recoveredValue159;
                  boolean recoveredValue160 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2122_;
                  if ((recoveredValue160 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprlzba recoveredValue161 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                     if (recoveredValue161 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprlzba recoveredValue162 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                        int recoveredValue163 = ((com.spire.presentation.packages.sprlzba)(recoveredValue162)).spr_u203C_;
                        com.spire.presentation.charts.CrossBetweenType recoveredValue164 = com.spire.presentation.charts.CrossBetweenType.NONE;
                        int recoveredValue165 = ((com.spire.presentation.charts.CrossBetweenType)(recoveredValue164)).getValue();
                        if (recoveredValue163 == recoveredValue165) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprlzba recoveredValue166 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                           ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2026_ = recoveredValue166;
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprxpba recoveredValue168 = new com.spire.presentation.packages.sprxpba();
                     ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2031_ = recoveredValue168;
                     com.spire.presentation.packages.sprxpba recoveredValue169 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2031_;
                     float recoveredValue170 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u203B_;
                     ((com.spire.presentation.packages.sprxpba)(recoveredValue169)).spr_u201D_ = recoveredValue170;
                     com.spire.presentation.packages.sprlzba recoveredValue171 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                     if (recoveredValue171 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprlzba recoveredValue172 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                        int recoveredValue173 = ((com.spire.presentation.packages.sprlzba)(recoveredValue172)).spr_u203C_;
                        com.spire.presentation.charts.CrossBetweenType recoveredValue174 = com.spire.presentation.charts.CrossBetweenType.NONE;
                        int recoveredValue175 = ((com.spire.presentation.charts.CrossBetweenType)(recoveredValue174)).getValue();
                        if (recoveredValue173 == recoveredValue175) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprlzba recoveredValue176 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                           ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2026_ = recoveredValue176;
                           return;
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprmcca recoveredValue177 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2018_;
               com.spire.presentation.packages.sprkyba recoveredValue179 = new com.spire.presentation.packages.sprkyba();
               ((com.spire.presentation.packages.sprmcca)(recoveredValue177)).spr_u2018_ = recoveredValue179;
               com.spire.presentation.packages.sprmcca recoveredValue180 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2018_;
               com.spire.presentation.packages.sprkyba recoveredValue181 = ((com.spire.presentation.packages.sprmcca)(recoveredValue180)).spr_u2018_;
               com.spire.presentation.charts.ChartDisplayUnitType recoveredValue182 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprkyba)(recoveredValue181)).spr_u201D_ = recoveredValue182;
               boolean recoveredValue183 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2339_;
               if ((recoveredValue183 ? 1 : 0) != 0) {
                  boolean recoveredValue184 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2122_;
                  if ((recoveredValue184 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprlzba recoveredValue185 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                     if (recoveredValue185 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprlzba recoveredValue186 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                        int recoveredValue187 = ((com.spire.presentation.packages.sprlzba)(recoveredValue186)).spr_u203C_;
                        com.spire.presentation.charts.CrossBetweenType recoveredValue188 = com.spire.presentation.charts.CrossBetweenType.NONE;
                        int recoveredValue189 = ((com.spire.presentation.charts.CrossBetweenType)(recoveredValue188)).getValue();
                        if (recoveredValue187 == recoveredValue189) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprlzba recoveredValue190 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                           ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2026_ = recoveredValue190;
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprxpba recoveredValue192 = new com.spire.presentation.packages.sprxpba();
                     ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2031_ = recoveredValue192;
                     com.spire.presentation.packages.sprxpba recoveredValue193 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2031_;
                     float recoveredValue194 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u203B_;
                     ((com.spire.presentation.packages.sprxpba)(recoveredValue193)).spr_u201D_ = recoveredValue194;
                     com.spire.presentation.packages.sprlzba recoveredValue195 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                     if (recoveredValue195 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprlzba recoveredValue196 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                        int recoveredValue197 = ((com.spire.presentation.packages.sprlzba)(recoveredValue196)).spr_u203C_;
                        com.spire.presentation.charts.CrossBetweenType recoveredValue198 = com.spire.presentation.charts.CrossBetweenType.NONE;
                        int recoveredValue199 = ((com.spire.presentation.charts.CrossBetweenType)(recoveredValue198)).getValue();
                        if (recoveredValue197 == recoveredValue199) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprlzba recoveredValue200 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                           ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2026_ = recoveredValue200;
                           return;
                        }
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprzmba recoveredValue202 = new com.spire.presentation.packages.sprzmba();
                  ((com.spire.presentation.packages.sprytba)(arg0)).spr_u203C_ = recoveredValue202;
                  com.spire.presentation.packages.sprzmba recoveredValue203 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u203C_;
                  float recoveredValue204 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u21A1_;
                  ((com.spire.presentation.packages.sprzmba)(recoveredValue203)).spr_u201D_ = recoveredValue204;
                  boolean recoveredValue205 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2122_;
                  if ((recoveredValue205 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.sprlzba recoveredValue206 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                     if (recoveredValue206 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprlzba recoveredValue207 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                        int recoveredValue208 = ((com.spire.presentation.packages.sprlzba)(recoveredValue207)).spr_u203C_;
                        com.spire.presentation.charts.CrossBetweenType recoveredValue209 = com.spire.presentation.charts.CrossBetweenType.NONE;
                        int recoveredValue210 = ((com.spire.presentation.charts.CrossBetweenType)(recoveredValue209)).getValue();
                        if (recoveredValue208 == recoveredValue210) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprlzba recoveredValue211 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                           ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2026_ = recoveredValue211;
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprxpba recoveredValue213 = new com.spire.presentation.packages.sprxpba();
                     ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2031_ = recoveredValue213;
                     com.spire.presentation.packages.sprxpba recoveredValue214 = ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2031_;
                     float recoveredValue215 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u203B_;
                     ((com.spire.presentation.packages.sprxpba)(recoveredValue214)).spr_u201D_ = recoveredValue215;
                     com.spire.presentation.packages.sprlzba recoveredValue216 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                     if (recoveredValue216 == null) {
                        return;
                     } else {
                        com.spire.presentation.packages.sprlzba recoveredValue217 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                        int recoveredValue218 = ((com.spire.presentation.packages.sprlzba)(recoveredValue217)).spr_u203C_;
                        com.spire.presentation.charts.CrossBetweenType recoveredValue219 = com.spire.presentation.charts.CrossBetweenType.NONE;
                        int recoveredValue220 = ((com.spire.presentation.charts.CrossBetweenType)(recoveredValue219)).getValue();
                        if (recoveredValue218 == recoveredValue220) {
                           return;
                        } else {
                           com.spire.presentation.packages.sprlzba recoveredValue221 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AC_;
                           ((com.spire.presentation.packages.sprytba)(arg0)).spr_u2026_ = recoveredValue221;
                           return;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_uFE3C__u3020_(com.spire.presentation.packages.sprmqba arg0, com.spire.presentation.packages.sprebca arg1, com.spire.presentation.packages.sprwvn arg2) throws java.lang.IllegalAccessException, java.lang.reflect.InvocationTargetException, java.lang.InstantiationException {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprwvn)(arg2)).size();
         if (recoveredValue2 >= recoveredValue4) {
            com.spire.presentation.packages.sprlgca recoveredValue5 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2020_;
            joinrecoveredValue6: {
      if (recoveredValue5 != null) {
               
               break joinrecoveredValue6;
            } else {
               com.spire.presentation.packages.sprlgca recoveredValue9 = new com.spire.presentation.packages.sprlgca();
               ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2020_ = recoveredValue9;
               
               break joinrecoveredValue6;
            }
            }
            com.spire.presentation.packages.sprlgca recoveredValue11 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2020_;
            int recoveredValue12 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_uFE3C_;
            ((com.spire.presentation.packages.sprlgca)(recoveredValue11)).spr_u201D_ = recoveredValue12;
            com.spire.presentation.packages.sprjaca recoveredValue14 = new com.spire.presentation.packages.sprjaca();
            ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00AE_ = recoveredValue14;
            com.spire.presentation.packages.sprjaca recoveredValue15 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00AE_;
            int recoveredValue16 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u201C_;
            ((com.spire.presentation.packages.sprjaca)(recoveredValue15)).spr_u2031_ = recoveredValue16;
            com.spire.presentation.packages.sprgcca recoveredValue17 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00B6_;
            joinrecoveredValue18: {
      if (recoveredValue17 != null) {
               
               break joinrecoveredValue18;
            } else {
               com.spire.presentation.packages.sprgcca recoveredValue21 = new com.spire.presentation.packages.sprgcca();
               ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00B6_ = recoveredValue21;
               
               break joinrecoveredValue18;
            }
            }
            com.spire.presentation.packages.sprgcca recoveredValue23 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00B6_;
            com.spire.presentation.charts.AxisPositionType recoveredValue24 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2326_;
            ((com.spire.presentation.packages.sprgcca)(recoveredValue23)).spr_u203C_ = recoveredValue24;
            com.spire.presentation.TriState recoveredValue25 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2046_;
            com.spire.presentation.TriState recoveredValue26 = com.spire.presentation.TriState.NULL;
            joinrecoveredValue27: {
      if (((java.lang.Object)(recoveredValue25)) == ((java.lang.Object)(recoveredValue26))) {
               
               break joinrecoveredValue27;
            } else {
               com.spire.presentation.packages.sprjyba recoveredValue29 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2046_;
               joinrecoveredValue30: {
         if (recoveredValue29 != null) {
                  
                  break joinrecoveredValue30;
               } else {
                  com.spire.presentation.packages.sprjyba recoveredValue33 = new com.spire.presentation.packages.sprjyba();
                  ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2046_ = recoveredValue33;
                  
                  break joinrecoveredValue30;
               }
               }
               com.spire.presentation.TriState recoveredValue35 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2046_;
               com.spire.presentation.TriState recoveredValue36 = com.spire.presentation.TriState.TRUE;
               if (((java.lang.Object)(recoveredValue35)) != ((java.lang.Object)(recoveredValue36))) {
                  com.spire.presentation.TriState recoveredValue37 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2046_;
                  com.spire.presentation.TriState recoveredValue38 = com.spire.presentation.TriState.FALSE;
                  if (((java.lang.Object)(recoveredValue37)) != ((java.lang.Object)(recoveredValue38))) {
                     com.spire.presentation.TriState recoveredValue39 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2046_;
                     com.spire.presentation.TriState recoveredValue40 = com.spire.presentation.TriState.NULL;
                     joinrecoveredValue41: {
               if (((java.lang.Object)(recoveredValue39)) != ((java.lang.Object)(recoveredValue40))) {
                        
                        break joinrecoveredValue41;
                     } else {
                        com.spire.presentation.packages.sprjyba recoveredValue43 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2046_;
                        com.spire.presentation.TriState recoveredValue44 = com.spire.presentation.TriState.NULL;
                        ((com.spire.presentation.packages.sprjyba)(recoveredValue43)).spr_u201D_ = recoveredValue44;
                        
                        break joinrecoveredValue41;
                     }
                     }
                     
                     break joinrecoveredValue27;
                  } else {
                     com.spire.presentation.packages.sprjyba recoveredValue47 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2046_;
                     com.spire.presentation.TriState recoveredValue48 = com.spire.presentation.TriState.TRUE;
                     ((com.spire.presentation.packages.sprjyba)(recoveredValue47)).spr_u201D_ = recoveredValue48;
                     
                     break joinrecoveredValue27;
                  }
               } else {
                  com.spire.presentation.packages.sprjyba recoveredValue50 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2046_;
                  com.spire.presentation.TriState recoveredValue51 = com.spire.presentation.TriState.FALSE;
                  ((com.spire.presentation.packages.sprjyba)(recoveredValue50)).spr_u201D_ = recoveredValue51;
                  
                  break joinrecoveredValue27;
               }
            }
            }
            com.spire.presentation.TextLineFormat recoveredValue53 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2327_;
            joinrecoveredValue54: {
      if (recoveredValue53 == null) {
               ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A9_ = null;
               
               break joinrecoveredValue54;
            } else {
               com.spire.presentation.TextLineFormat recoveredValue56 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2327_;
               com.spire.presentation.drawing.LineFillFormat recoveredValue57 = ((com.spire.presentation.TextLineFormat)(recoveredValue56)).getFillFormat();
               com.spire.presentation.drawing.FillFormatType recoveredValue58 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue57)).getFillType();
               com.spire.presentation.drawing.FillFormatType recoveredValue59 = com.spire.presentation.drawing.FillFormatType.NONE;
               if (((java.lang.Object)(recoveredValue58)) == ((java.lang.Object)(recoveredValue59))) {
                  ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A9_ = null;
                  
                  break joinrecoveredValue54;
               } else {
                  com.spire.presentation.packages.sprznba recoveredValue61 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A9_;
                  joinrecoveredValue62: {
            if (recoveredValue61 != null) {
                     
                     break joinrecoveredValue62;
                  } else {
                     com.spire.presentation.packages.sprznba recoveredValue65 = new com.spire.presentation.packages.sprznba();
                     ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A9_ = recoveredValue65;
                     
                     break joinrecoveredValue62;
                  }
                  }
                  java.lang.String recoveredValue67 = "http://schemas.openxmlformats.org/drawingml/2006/chart";
                  java.lang.String recoveredValue68 = recoveredValue67;
                  com.spire.presentation.packages.sprfpz recoveredValue69 = ((com.spire.presentation.packages.sprebca)(arg1)).spr_uFEFF__u2014_;
                  com.spire.presentation.packages.sprhfr recoveredValue70 = ((com.spire.presentation.packages.sprfpz)(recoveredValue69)).spr_u252F__u253B_();
                  java.lang.String recoveredValue71 = ((com.spire.presentation.packages.sprhfr)(recoveredValue70)).spr_u233E__u253B_((java.lang.String)(recoveredValue68));
                  java.lang.String recoveredValue72 = recoveredValue71;
                  com.spire.presentation.packages.sprznba recoveredValue73 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A9_;
                  com.spire.presentation.packages.sprfpz recoveredValue74 = ((com.spire.presentation.packages.sprebca)(arg1)).spr_uFEFF__u2014_;
                  java.lang.String recoveredValue75 = "spPr";
                  com.spire.presentation.packages.sprqwq recoveredValue76 = ((com.spire.presentation.packages.sprfpz)(recoveredValue74)).createElement((java.lang.String)(recoveredValue72), (java.lang.String)(recoveredValue75), (java.lang.String)(recoveredValue68));
                  com.spire.presentation.packages.sprecz recoveredValue77 = (com.spire.presentation.packages.sprecz)((java.lang.Object)(recoveredValue76));
                  ((com.spire.presentation.packages.sprznba)(recoveredValue73)).spr_u201D_ = recoveredValue77;
                  com.spire.presentation.packages.sprznba recoveredValue78 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A9_;
                  com.spire.presentation.packages.sprecz recoveredValue79 = ((com.spire.presentation.packages.sprznba)(recoveredValue78)).spr_u201D_;
                  ((com.spire.presentation.packages.sprecz)(recoveredValue79)).spr_u2157__u253B_();
                  com.spire.presentation.TextLineFormat recoveredValue80 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2327_;
                  com.spire.presentation.packages.sprznba recoveredValue81 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A9_;
                  com.spire.presentation.packages.sprecz recoveredValue82 = ((com.spire.presentation.packages.sprznba)(recoveredValue81)).spr_u201D_;
                  java.lang.String recoveredValue83 = "ln";
                  ((com.spire.presentation.TextLineFormat)(recoveredValue80)).spr_u2153__u253B_((com.spire.presentation.packages.sprhfr)(recoveredValue82), (java.lang.String)(recoveredValue83));
                  
                  break joinrecoveredValue54;
               }
            }
            }
            com.spire.presentation.TextLineFormat recoveredValue85 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u224B_;
            joinrecoveredValue86: {
      if (recoveredValue85 == null) {
               ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2019_ = null;
               
               break joinrecoveredValue86;
            } else {
               com.spire.presentation.TextLineFormat recoveredValue88 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u224B_;
               com.spire.presentation.drawing.LineFillFormat recoveredValue89 = ((com.spire.presentation.TextLineFormat)(recoveredValue88)).getFillFormat();
               com.spire.presentation.drawing.FillFormatType recoveredValue90 = ((com.spire.presentation.drawing.LineFillFormat)(recoveredValue89)).getFillType();
               com.spire.presentation.drawing.FillFormatType recoveredValue91 = com.spire.presentation.drawing.FillFormatType.NONE;
               if (((java.lang.Object)(recoveredValue90)) == ((java.lang.Object)(recoveredValue91))) {
                  ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2019_ = null;
                  
                  break joinrecoveredValue86;
               } else {
                  com.spire.presentation.packages.sprhoba recoveredValue93 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2019_;
                  joinrecoveredValue94: {
            if (recoveredValue93 != null) {
                     
                     break joinrecoveredValue94;
                  } else {
                     com.spire.presentation.packages.sprhoba recoveredValue97 = new com.spire.presentation.packages.sprhoba();
                     ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2019_ = recoveredValue97;
                     
                     break joinrecoveredValue94;
                  }
                  }
                  java.lang.String recoveredValue99 = "http://schemas.openxmlformats.org/drawingml/2006/chart";
                  java.lang.String recoveredValue100 = recoveredValue99;
                  com.spire.presentation.packages.sprfpz recoveredValue101 = ((com.spire.presentation.packages.sprebca)(arg1)).spr_uFEFF__u2014_;
                  com.spire.presentation.packages.sprhfr recoveredValue102 = ((com.spire.presentation.packages.sprfpz)(recoveredValue101)).spr_u252F__u253B_();
                  java.lang.String recoveredValue103 = ((com.spire.presentation.packages.sprhfr)(recoveredValue102)).spr_u233E__u253B_((java.lang.String)(recoveredValue100));
                  java.lang.String recoveredValue104 = recoveredValue103;
                  com.spire.presentation.packages.sprhoba recoveredValue105 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2019_;
                  com.spire.presentation.packages.sprfpz recoveredValue106 = ((com.spire.presentation.packages.sprebca)(arg1)).spr_uFEFF__u2014_;
                  java.lang.String recoveredValue107 = "spPr";
                  com.spire.presentation.packages.sprqwq recoveredValue108 = ((com.spire.presentation.packages.sprfpz)(recoveredValue106)).createElement((java.lang.String)(recoveredValue104), (java.lang.String)(recoveredValue107), (java.lang.String)(recoveredValue100));
                  com.spire.presentation.packages.sprecz recoveredValue109 = (com.spire.presentation.packages.sprecz)((java.lang.Object)(recoveredValue108));
                  ((com.spire.presentation.packages.sprhoba)(recoveredValue105)).spr_u2031_ = recoveredValue109;
                  com.spire.presentation.packages.sprhoba recoveredValue110 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2019_;
                  com.spire.presentation.packages.sprecz recoveredValue111 = ((com.spire.presentation.packages.sprhoba)(recoveredValue110)).spr_u2031_;
                  ((com.spire.presentation.packages.sprecz)(recoveredValue111)).spr_u2157__u253B_();
                  com.spire.presentation.TextLineFormat recoveredValue112 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u224B_;
                  com.spire.presentation.packages.sprhoba recoveredValue113 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2019_;
                  com.spire.presentation.packages.sprecz recoveredValue114 = ((com.spire.presentation.packages.sprhoba)(recoveredValue113)).spr_u2031_;
                  java.lang.String recoveredValue115 = "ln";
                  ((com.spire.presentation.TextLineFormat)(recoveredValue112)).spr_u2153__u253B_((com.spire.presentation.packages.sprhfr)(recoveredValue114), (java.lang.String)(recoveredValue115));
                  
                  break joinrecoveredValue86;
               }
            }
            }
            com.spire.presentation.charts.ChartType recoveredValue117 = ((com.spire.presentation.packages.sprebca)(arg1)).getType();
            boolean recoveredValue118 = com.spire.presentation.packages.sprebca.spr_u2588__u3028_((com.spire.presentation.charts.ChartType)(recoveredValue117));
            joinrecoveredValue119: {
      if ((recoveredValue118 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprmnba recoveredValue120 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2018_;
               joinrecoveredValue121: {
         if (recoveredValue120 != null) {
                  
                  break joinrecoveredValue121;
               } else {
                  com.spire.presentation.charts.TickMarkType recoveredValue123 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2019_;
                  com.spire.presentation.charts.TickMarkType recoveredValue124 = com.spire.presentation.charts.TickMarkType.TICK_MARK_CROSS;
                  if (((java.lang.Object)(recoveredValue123)) == ((java.lang.Object)(recoveredValue124))) {
                     
                     break joinrecoveredValue121;
                  } else {
                     com.spire.presentation.packages.sprmnba recoveredValue127 = new com.spire.presentation.packages.sprmnba();
                     ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2018_ = recoveredValue127;
                     
                     break joinrecoveredValue121;
                  }
               }
               }
               com.spire.presentation.packages.sprmnba recoveredValue129 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2018_;
               joinrecoveredValue130: {
         if (recoveredValue129 == null) {
                  
                  break joinrecoveredValue130;
               } else {
                  com.spire.presentation.packages.sprmnba recoveredValue132 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2018_;
                  com.spire.presentation.charts.TickMarkType recoveredValue133 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2019_;
                  ((com.spire.presentation.packages.sprmnba)(recoveredValue132)).spr_u201D_ = recoveredValue133;
                  
                  break joinrecoveredValue130;
               }
               }
               com.spire.presentation.packages.sprnmba recoveredValue135 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u203C_;
               joinrecoveredValue136: {
         if (recoveredValue135 != null) {
                  
                  break joinrecoveredValue136;
               } else {
                  com.spire.presentation.charts.TickMarkType recoveredValue138 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2031_;
                  com.spire.presentation.charts.TickMarkType recoveredValue139 = com.spire.presentation.charts.TickMarkType.TICK_MARK_CROSS;
                  if (((java.lang.Object)(recoveredValue138)) == ((java.lang.Object)(recoveredValue139))) {
                     
                     break joinrecoveredValue136;
                  } else {
                     com.spire.presentation.packages.sprnmba recoveredValue142 = new com.spire.presentation.packages.sprnmba();
                     ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u203C_ = recoveredValue142;
                     
                     break joinrecoveredValue136;
                  }
               }
               }
               com.spire.presentation.packages.sprnmba recoveredValue144 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u203C_;
               joinrecoveredValue145: {
         if (recoveredValue144 == null) {
                  
                  break joinrecoveredValue145;
               } else {
                  com.spire.presentation.packages.sprnmba recoveredValue147 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u203C_;
                  com.spire.presentation.charts.TickMarkType recoveredValue148 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2031_;
                  ((com.spire.presentation.packages.sprnmba)(recoveredValue147)).spr_u2026_ = recoveredValue148;
                  
                  break joinrecoveredValue145;
               }
               }
               
               break joinrecoveredValue119;
            } else {
               com.spire.presentation.charts.TickMarkType recoveredValue151 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2031_;
               com.spire.presentation.charts.TickMarkType recoveredValue152 = com.spire.presentation.charts.TickMarkType.TICK_MARK_NONE;
               joinrecoveredValue153: {
         if (((java.lang.Object)(recoveredValue151)) == ((java.lang.Object)(recoveredValue152))) {
                  
                  break joinrecoveredValue153;
               } else {
                  com.spire.presentation.packages.sprnmba recoveredValue156 = new com.spire.presentation.packages.sprnmba();
                  ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u203C_ = recoveredValue156;
                  com.spire.presentation.packages.sprnmba recoveredValue157 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u203C_;
                  com.spire.presentation.charts.TickMarkType recoveredValue158 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2031_;
                  ((com.spire.presentation.packages.sprnmba)(recoveredValue157)).spr_u2026_ = recoveredValue158;
                  
                  break joinrecoveredValue153;
               }
               }
               com.spire.presentation.charts.TickMarkType recoveredValue160 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2019_;
               com.spire.presentation.charts.TickMarkType recoveredValue161 = com.spire.presentation.charts.TickMarkType.TICK_MARK_NONE;
               if (((java.lang.Object)(recoveredValue160)) == ((java.lang.Object)(recoveredValue161))) {
                  
                  break joinrecoveredValue119;
               } else {
                  com.spire.presentation.packages.sprmnba recoveredValue164 = new com.spire.presentation.packages.sprmnba();
                  ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2018_ = recoveredValue164;
                  com.spire.presentation.packages.sprmnba recoveredValue165 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2018_;
                  com.spire.presentation.charts.TickMarkType recoveredValue166 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2019_;
                  ((com.spire.presentation.packages.sprmnba)(recoveredValue165)).spr_u201D_ = recoveredValue166;
                  
                  break joinrecoveredValue119;
               }
            }
            }
            com.spire.presentation.packages.sprwlba recoveredValue168 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
            joinrecoveredValue169: {
      if (recoveredValue168 != null) {
               
               break joinrecoveredValue169;
            } else {
               com.spire.presentation.packages.sprwlba recoveredValue172 = new com.spire.presentation.packages.sprwlba();
               ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_ = recoveredValue172;
               
               break joinrecoveredValue169;
            }
            }
            boolean recoveredValue174 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u21C7_;
            joinrecoveredValue175: {
      if ((recoveredValue174 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprwlba recoveredValue176 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
               ((com.spire.presentation.packages.sprwlba)(recoveredValue176)).spr_u2026_ = null;
               
               break joinrecoveredValue175;
            } else {
               com.spire.presentation.packages.sprwlba recoveredValue178 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
               com.spire.presentation.packages.sprmuba recoveredValue180 = new com.spire.presentation.packages.sprmuba();
               ((com.spire.presentation.packages.sprwlba)(recoveredValue178)).spr_u2026_ = recoveredValue180;
               com.spire.presentation.packages.sprwlba recoveredValue181 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
               com.spire.presentation.packages.sprmuba recoveredValue182 = ((com.spire.presentation.packages.sprwlba)(recoveredValue181)).spr_u2026_;
               double recoveredValue183 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u201D_;
               ((com.spire.presentation.packages.sprmuba)(recoveredValue182)).spr_u201D_ = recoveredValue183;
               
               break joinrecoveredValue175;
            }
            }
            boolean recoveredValue185 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u224C_;
            joinrecoveredValue186: {
      if ((recoveredValue185 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprwlba recoveredValue187 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
               ((com.spire.presentation.packages.sprwlba)(recoveredValue187)).spr_u203C_ = null;
               
               break joinrecoveredValue186;
            } else {
               com.spire.presentation.packages.sprwlba recoveredValue189 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
               com.spire.presentation.packages.sprvlba recoveredValue191 = new com.spire.presentation.packages.sprvlba();
               ((com.spire.presentation.packages.sprwlba)(recoveredValue189)).spr_u203C_ = recoveredValue191;
               com.spire.presentation.packages.sprwlba recoveredValue192 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
               com.spire.presentation.packages.sprvlba recoveredValue193 = ((com.spire.presentation.packages.sprwlba)(recoveredValue192)).spr_u203C_;
               double recoveredValue194 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u222B_;
               java.lang.Double recoveredValue195 = java.lang.Double.valueOf((double)(recoveredValue194));
               ((com.spire.presentation.packages.sprvlba)(recoveredValue193)).spr_u201D_ = recoveredValue195;
               
               break joinrecoveredValue186;
            }
            }
            boolean recoveredValue197 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2026_;
            joinrecoveredValue198: {
      if ((recoveredValue197 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprwlba recoveredValue199 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
               ((com.spire.presentation.packages.sprwlba)(recoveredValue199)).spr_u2031_ = null;
               
               break joinrecoveredValue198;
            } else {
               com.spire.presentation.packages.sprwlba recoveredValue201 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
               com.spire.presentation.packages.sprnsba recoveredValue203 = new com.spire.presentation.packages.sprnsba();
               ((com.spire.presentation.packages.sprwlba)(recoveredValue201)).spr_u2031_ = recoveredValue203;
               com.spire.presentation.packages.sprwlba recoveredValue204 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
               com.spire.presentation.packages.sprnsba recoveredValue205 = ((com.spire.presentation.packages.sprwlba)(recoveredValue204)).spr_u2031_;
               int recoveredValue206 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2042_;
               ((com.spire.presentation.packages.sprnsba)(recoveredValue205)).spr_u201D_ = recoveredValue206;
               
               break joinrecoveredValue198;
            }
            }
            com.spire.presentation.packages.sprwlba recoveredValue208 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
            com.spire.presentation.packages.sprzdca recoveredValue210 = new com.spire.presentation.packages.sprzdca();
            ((com.spire.presentation.packages.sprwlba)(recoveredValue208)).spr_u201C_ = recoveredValue210;
            boolean recoveredValue211 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2013_;
            joinrecoveredValue212: {
      if ((recoveredValue211 ? 1 : 0) == 0) {
               
               break joinrecoveredValue212;
            } else {
               com.spire.presentation.packages.sprwlba recoveredValue214 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
               com.spire.presentation.packages.sprzdca recoveredValue215 = ((com.spire.presentation.packages.sprwlba)(recoveredValue214)).spr_u201C_;
               com.spire.presentation.packages.sprrwba recoveredValue216 = com.spire.presentation.packages.sprrwba.spr_u203C_;
               ((com.spire.presentation.packages.sprzdca)(recoveredValue215)).spr_u201D_ = recoveredValue216;
               
               break joinrecoveredValue212;
            }
            }
            float recoveredValue218 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232C_;
            int recoveredValue219 = (recoveredValue218 > 0.0F ? 1 : recoveredValue218 == 0.0F ? 0 : -1);
            joinrecoveredValue220: {
      if (recoveredValue219 < 0) {
               
               break joinrecoveredValue220;
            } else {
               com.spire.presentation.packages.sprwlba recoveredValue222 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_uFE3B_;
               float recoveredValue223 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232C_;
               java.lang.Float recoveredValue224 = java.lang.Float.valueOf((float)(recoveredValue223));
               ((com.spire.presentation.packages.sprwlba)(recoveredValue222)).spr_u201D_ = recoveredValue224;
               
               break joinrecoveredValue220;
            }
            }
            com.spire.presentation.packages.sprwvba recoveredValue227 = new com.spire.presentation.packages.sprwvba();
            ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2122_ = recoveredValue227;
            com.spire.presentation.packages.sprwvba recoveredValue228 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2122_;
            com.spire.presentation.charts.TickLabelPositionType recoveredValue229 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u232D_;
            ((com.spire.presentation.packages.sprwvba)(recoveredValue228)).spr_u201D_ = recoveredValue229;
            boolean recoveredValue230 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u21AE_;
            joinrecoveredValue231: {
      if ((recoveredValue230 ? 1 : 0) == 0) {
               ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2021_ = null;
               
               break joinrecoveredValue231;
            } else {
               java.lang.String recoveredValue233 = "";
               com.spire.presentation.charts.entity.ChartTextArea recoveredValue234 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u222D_;
               com.spire.presentation.ITextFrameProperties recoveredValue235 = ((com.spire.presentation.charts.entity.ChartTextArea)(recoveredValue234)).getTextProperties();
               java.lang.String recoveredValue236 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue235)).getText();
               java.lang.String recoveredValue237 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue236));
               boolean recoveredValue238 = ((java.lang.String)(recoveredValue233)).equals((java.lang.Object)(recoveredValue237));
               if ((recoveredValue238 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprzoba recoveredValue240 = new com.spire.presentation.packages.sprzoba();
                  ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2021_ = recoveredValue240;
                  com.spire.presentation.charts.entity.ChartTextArea recoveredValue241 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u222D_;
                  ((com.spire.presentation.charts.entity.ChartTextArea)(recoveredValue241)).spr_u215B__u3020_((com.spire.presentation.packages.sprebca)(arg1));
                  com.spire.presentation.charts.entity.ChartTextArea recoveredValue242 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u222D_;
                  com.spire.presentation.packages.sprzoba recoveredValue243 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2021_;
                  ((com.spire.presentation.charts.entity.ChartTextArea)(recoveredValue242)).spr_u2588__u3020_((com.spire.presentation.packages.sprzoba)(recoveredValue243));
                  
                  break joinrecoveredValue231;
               } else {
                  com.spire.presentation.charts.entity.ChartTextArea recoveredValue245 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u222D_;
                  com.spire.presentation.packages.sprrpba recoveredValue246 = ((com.spire.presentation.charts.entity.ChartTextArea)(recoveredValue245)).spr_u00B6_;
                  if (recoveredValue246 == null) {
                     ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2021_ = null;
                     
                     break joinrecoveredValue231;
                  } else {
                     com.spire.presentation.packages.sprzoba recoveredValue249 = new com.spire.presentation.packages.sprzoba();
                     ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2021_ = recoveredValue249;
                     com.spire.presentation.charts.entity.ChartTextArea recoveredValue250 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u222D_;
                     ((com.spire.presentation.charts.entity.ChartTextArea)(recoveredValue250)).spr_u215B__u3020_((com.spire.presentation.packages.sprebca)(arg1));
                     com.spire.presentation.charts.entity.ChartTextArea recoveredValue251 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u222D_;
                     com.spire.presentation.packages.sprzoba recoveredValue252 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2021_;
                     ((com.spire.presentation.charts.entity.ChartTextArea)(recoveredValue251)).spr_u2588__u3020_((com.spire.presentation.packages.sprzoba)(recoveredValue252));
                     
                     break joinrecoveredValue231;
                  }
               }
            }
            }
            com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue254 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u233B_;
            joinrecoveredValue255: {
      if (recoveredValue254 == null) {
               
               break joinrecoveredValue255;
            } else {
               java.lang.String recoveredValue257 = "http://schemas.openxmlformats.org/drawingml/2006/chart";
               java.lang.String recoveredValue258 = recoveredValue257;
               com.spire.presentation.packages.sprfpz recoveredValue259 = ((com.spire.presentation.packages.sprebca)(arg1)).spr_uFEFF__u2014_;
               com.spire.presentation.packages.sprhfr recoveredValue260 = ((com.spire.presentation.packages.sprfpz)(recoveredValue259)).spr_u252F__u253B_();
               java.lang.String recoveredValue261 = ((com.spire.presentation.packages.sprhfr)(recoveredValue260)).spr_u233E__u253B_((java.lang.String)(recoveredValue258));
               java.lang.String recoveredValue262 = recoveredValue261;
               com.spire.presentation.packages.sprfpz recoveredValue263 = ((com.spire.presentation.packages.sprebca)(arg1)).spr_uFEFF__u2014_;
               java.lang.String recoveredValue264 = "spPr";
               com.spire.presentation.packages.sprqwq recoveredValue265 = ((com.spire.presentation.packages.sprfpz)(recoveredValue263)).createElement((java.lang.String)(recoveredValue262), (java.lang.String)(recoveredValue264), (java.lang.String)(recoveredValue258));
               com.spire.presentation.packages.sprecz recoveredValue266 = (com.spire.presentation.packages.sprecz)((java.lang.Object)(recoveredValue265));
               ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A7_ = recoveredValue266;
               com.spire.presentation.packages.sprecz recoveredValue267 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A7_;
               ((com.spire.presentation.packages.sprecz)(recoveredValue267)).spr_u2157__u253B_();
               com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue268 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u233B_;
               com.spire.presentation.packages.sprecz recoveredValue269 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u00A7_;
               ((com.spire.presentation.charts.entity.ChartEffectFormat)(recoveredValue268)).spr_u2520__u3020_((com.spire.presentation.packages.sprhfr)(recoveredValue269));
               
               break joinrecoveredValue255;
            }
            }
            com.spire.presentation.packages.sprxbca recoveredValue271 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2328_;
            joinrecoveredValue272: {
      if (recoveredValue271 == null) {
               
               break joinrecoveredValue272;
            } else {
               com.spire.presentation.packages.sprxbca recoveredValue274 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2328_;
               com.spire.presentation.collections.ParagraphCollection recoveredValue275 = ((com.spire.presentation.packages.sprxbca)(recoveredValue274)).getParagraphs();
               com.spire.presentation.ParagraphEx recoveredValue276 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue275)).get((int)(0));
               com.spire.presentation.TextParagraphProperties recoveredValue277 = ((com.spire.presentation.ParagraphEx)(recoveredValue276)).getParagraphProperties();
               com.spire.presentation.PortionFormatEx recoveredValue278 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue277)).getDefaultTextRangeProperties();
               com.spire.presentation.PortionFormatEx recoveredValue279 = recoveredValue278;
               float recoveredValue280 = ((com.spire.presentation.PortionFormatEx)(recoveredValue278)).getFontHeight();
               boolean recoveredValue281 = java.lang.Float.isNaN((float)(recoveredValue280));
               if ((recoveredValue281 ? 1 : 0) == 0) {
                  com.spire.presentation.packages.sprxbca recoveredValue282 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2328_;
                  ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u201C_ = recoveredValue282;
                  
                  break joinrecoveredValue272;
               } else {
                  com.spire.presentation.TriState recoveredValue284 = ((com.spire.presentation.PortionFormatEx)(recoveredValue279)).isBold();
                  int recoveredValue285 = ((com.spire.presentation.TriState)(recoveredValue284)).getValue();
                  com.spire.presentation.TriState recoveredValue286 = com.spire.presentation.TriState.TRUE;
                  int recoveredValue287 = ((com.spire.presentation.TriState)(recoveredValue286)).getValue();
                  if (recoveredValue285 == recoveredValue287) {
                     com.spire.presentation.packages.sprxbca recoveredValue288 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2328_;
                     ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u201C_ = recoveredValue288;
                     
                     break joinrecoveredValue272;
                  } else {
                     com.spire.presentation.TriState recoveredValue290 = ((com.spire.presentation.PortionFormatEx)(recoveredValue279)).isItalic();
                     com.spire.presentation.TriState recoveredValue291 = com.spire.presentation.TriState.TRUE;
                     if (((java.lang.Object)(recoveredValue290)) == ((java.lang.Object)(recoveredValue291))) {
                        com.spire.presentation.packages.sprxbca recoveredValue292 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2328_;
                        ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u201C_ = recoveredValue292;
                        
                        break joinrecoveredValue272;
                     } else {
                        com.spire.presentation.TextFont recoveredValue294 = ((com.spire.presentation.PortionFormatEx)(recoveredValue279)).getLatinFont();
                        if (recoveredValue294 != null) {
                           com.spire.presentation.packages.sprxbca recoveredValue295 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2328_;
                           ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u201C_ = recoveredValue295;
                           
                           break joinrecoveredValue272;
                        } else {
                           com.spire.presentation.TextFont recoveredValue297 = ((com.spire.presentation.PortionFormatEx)(recoveredValue279)).getEastAsianFont();
                           if (recoveredValue297 == null) {
                              com.spire.presentation.packages.sprxbca recoveredValue298 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2328_;
                              java.lang.Float recoveredValue299 = ((com.spire.presentation.packages.sprxbca)(recoveredValue298)).spr_u2021_;
                              float recoveredValue300 = ((java.lang.Float)(recoveredValue299)).floatValue();
                              int recoveredValue301 = (recoveredValue300 > 0.0F ? 1 : recoveredValue300 == 0.0F ? 0 : -1);
                              if (recoveredValue301 != 0) {
                                 com.spire.presentation.packages.sprxbca recoveredValue302 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2328_;
                                 ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u201C_ = recoveredValue302;
                                 com.spire.presentation.packages.sprxbca recoveredValue303 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u201C_;
                                 com.spire.presentation.collections.ParagraphCollection recoveredValue304 = ((com.spire.presentation.packages.sprxbca)(recoveredValue303)).getParagraphs();
                                 com.spire.presentation.ParagraphEx recoveredValue305 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue304)).get((int)(0));
                                 com.spire.presentation.TextParagraphProperties recoveredValue306 = ((com.spire.presentation.ParagraphEx)(recoveredValue305)).getParagraphProperties();
                                 ((com.spire.presentation.TextParagraphProperties)(recoveredValue306)).spr_u232E_ = ((1 & 1) != 0);
                                 
                                 break joinrecoveredValue272;
                              } else {
                                 com.spire.presentation.packages.sprxbca recoveredValue308 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2328_;
                                 java.lang.Float recoveredValue309 = ((com.spire.presentation.packages.sprxbca)(recoveredValue308)).spr_u2021_;
                                 float recoveredValue310 = ((java.lang.Float)(recoveredValue309)).floatValue();
                                 boolean recoveredValue311 = java.lang.Float.isNaN((float)(recoveredValue310));
                                 if ((recoveredValue311 ? 1 : 0) != 0) {
                                    
                                    break joinrecoveredValue272;
                                 } else {
                                    com.spire.presentation.packages.sprxbca recoveredValue313 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2328_;
                                    ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u201C_ = recoveredValue313;
                                    com.spire.presentation.packages.sprxbca recoveredValue314 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u201C_;
                                    com.spire.presentation.collections.ParagraphCollection recoveredValue315 = ((com.spire.presentation.packages.sprxbca)(recoveredValue314)).getParagraphs();
                                    com.spire.presentation.ParagraphEx recoveredValue316 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue315)).get((int)(0));
                                    com.spire.presentation.TextParagraphProperties recoveredValue317 = ((com.spire.presentation.ParagraphEx)(recoveredValue316)).getParagraphProperties();
                                    ((com.spire.presentation.TextParagraphProperties)(recoveredValue317)).spr_u232E_ = ((1 & 1) != 0);
                                    
                                    break joinrecoveredValue272;
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprxbca recoveredValue319 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2328_;
                              ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u201C_ = recoveredValue319;
                              
                              break joinrecoveredValue272;
                           }
                        }
                     }
                  }
               }
            }
            }
            java.lang.String recoveredValue321 = "";
            java.lang.String recoveredValue322 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2020_;
            java.lang.String recoveredValue323 = com.spire.presentation.packages.sprraia.spr_u2542__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue322));
            boolean recoveredValue324 = ((java.lang.String)(recoveredValue321)).equals((java.lang.Object)(recoveredValue323));
            joinrecoveredValue325: {
      if ((recoveredValue324 ? 1 : 0) != 0) {
               ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2031_ = null;
               
               break joinrecoveredValue325;
            } else {
               com.spire.presentation.packages.sprtpba recoveredValue327 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2031_;
               joinrecoveredValue328: {
         if (recoveredValue327 != null) {
                  
                  break joinrecoveredValue328;
               } else {
                  com.spire.presentation.packages.sprtpba recoveredValue331 = new com.spire.presentation.packages.sprtpba();
                  ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2031_ = recoveredValue331;
                  
                  break joinrecoveredValue328;
               }
               }
               com.spire.presentation.packages.sprtpba recoveredValue333 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2031_;
               java.lang.String recoveredValue334 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2020_;
               ((com.spire.presentation.packages.sprtpba)(recoveredValue333)).spr_u203C_ = recoveredValue334;
               com.spire.presentation.packages.sprtpba recoveredValue335 = ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2031_;
               boolean recoveredValue336 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2243_;
               ((com.spire.presentation.packages.sprtpba)(recoveredValue335)).spr_u2031_ = recoveredValue336;
               
               break joinrecoveredValue325;
            }
            }
            boolean recoveredValue338 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00AE_;
            if (!((recoveredValue338 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprwsba recoveredValue340 = new com.spire.presentation.packages.sprwsba();
               ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2026_ = recoveredValue340;
               return;
            }
            ((com.spire.presentation.packages.sprmqba)(arg0)).spr_u2026_ = null;
            return;
         } else {
            java.lang.Object recoveredValue341 = ((com.spire.presentation.packages.sprwvn)(arg2)).get((int)(recoveredValue1));
            com.spire.presentation.packages.sprmqba recoveredValue342 = (com.spire.presentation.packages.sprmqba)((java.lang.Object)(recoveredValue341));
            com.spire.presentation.packages.sprmqba recoveredValue343 = recoveredValue342;
            com.spire.presentation.packages.sprlgca recoveredValue344 = ((com.spire.presentation.packages.sprmqba)(recoveredValue342)).spr_u2020_;
            int recoveredValue345 = ((com.spire.presentation.packages.sprlgca)(recoveredValue344)).spr_u201D_;
            int recoveredValue346 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u201C_;
            joinrecoveredValue347: {
      if (recoveredValue345 != recoveredValue346) {
               
               break joinrecoveredValue347;
            } else {
               com.spire.presentation.charts.ChartCrossesType recoveredValue349 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2022_;
               com.spire.presentation.charts.ChartCrossesType recoveredValue350 = com.spire.presentation.charts.ChartCrossesType.CUSTOM;
               if (((java.lang.Object)(recoveredValue349)) != ((java.lang.Object)(recoveredValue350))) {
                  com.spire.presentation.packages.sprsaca recoveredValue352 = new com.spire.presentation.packages.sprsaca();
                  ((com.spire.presentation.packages.sprmqba)(recoveredValue343)).spr_u2022_ = recoveredValue352;
                  com.spire.presentation.packages.sprsaca recoveredValue353 = ((com.spire.presentation.packages.sprmqba)(recoveredValue343)).spr_u2022_;
                  com.spire.presentation.charts.ChartCrossesType recoveredValue354 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u2022_;
                  ((com.spire.presentation.packages.sprsaca)(recoveredValue353)).spr_u201D_ = recoveredValue354;
                  
                  break joinrecoveredValue347;
               } else {
                  com.spire.presentation.packages.sprnfca recoveredValue357 = new com.spire.presentation.packages.sprnfca();
                  ((com.spire.presentation.packages.sprmqba)(recoveredValue343)).spr_u203B_ = recoveredValue357;
                  float recoveredValue358 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00A9_;
                  boolean recoveredValue359 = java.lang.Float.isNaN((float)(recoveredValue358));
                  if ((recoveredValue359 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprnfca recoveredValue360 = ((com.spire.presentation.packages.sprmqba)(recoveredValue343)).spr_u203B_;
                     float recoveredValue361 = ((com.spire.presentation.charts.entity.ChartAxis)(this)).spr_u00A9_;
                     ((com.spire.presentation.packages.sprnfca)(recoveredValue360)).spr_u2031_ = recoveredValue361;
                     
                     break joinrecoveredValue347;
                  } else {
                     com.spire.presentation.packages.sprnfca recoveredValue363 = ((com.spire.presentation.packages.sprmqba)(recoveredValue343)).spr_u203B_;
                     ((com.spire.presentation.packages.sprnfca)(recoveredValue363)).spr_u2031_ = 0.0F;
                     
                     break joinrecoveredValue347;
                  }
               }
            }
            }
            int recoveredValue365 = recoveredValue1 + (1);
            int recoveredValue366 = (int)(recoveredValue365);
            int recoveredValue367 = (int)(recoveredValue365);
            recoveredValue1 = recoveredValue366;
            recoveredValue2 = recoveredValue367;
            continue looprecoveredValue3;
         }
      }
   }
}
