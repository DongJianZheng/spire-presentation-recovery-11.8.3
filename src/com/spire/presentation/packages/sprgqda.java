package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class sprgqda extends sprkxca {
   public static HashMap<Integer, Integer> spr_u201D_ = new HashMap<>();
   public static HashMap<Integer, Integer> spr_u2031_ = new HashMap<>();

   @Override
   public char spr_u252E__u215B_/* $VF was: spr┮⅛ */(byte i) {
      return (char)spr_u2031_.get(i & 0xFF).intValue();
   }

   @Override
   public byte spr_u2444__u215C_/* $VF was: spr⑄⅜ */(char i) {
      if (spr_u201D_.containsKey(i)) {
         return spr_u201D_.get(i).byteValue();
      }

      short short3;
      switch (i) {
         case 933:
            short3 = 203;


            int short2 = 203;
            break;
         case 63648:
            short short1;
            short3 = short1 = 255;
            break;
         default:
            byte b0;
            short3 = b0 = 63;
      }

      return (byte)short3;
   }

   static {
      spr_u2031_.put(0, 0);
      spr_u2031_.put(1, 1);
      spr_u2031_.put(2, 2);
      spr_u2031_.put(3, 3);
      spr_u2031_.put(4, 4);
      spr_u2031_.put(5, 5);
      spr_u2031_.put(6, 6);
      spr_u2031_.put(7, 7);
      spr_u2031_.put(8, 8);
      spr_u2031_.put(9, 9);
      spr_u2031_.put(10, 10);
      spr_u2031_.put(11, 11);
      spr_u2031_.put(12, 12);
      spr_u2031_.put(13, 13);
      spr_u2031_.put(14, 14);
      spr_u2031_.put(15, 15);
      spr_u2031_.put(16, 16);
      spr_u2031_.put(17, 17);
      spr_u2031_.put(18, 18);
      spr_u2031_.put(19, 19);
      spr_u2031_.put(20, 20);
      spr_u2031_.put(21, 21);
      spr_u2031_.put(22, 22);
      spr_u2031_.put(23, 23);
      spr_u2031_.put(24, 24);
      spr_u2031_.put(25, 25);
      spr_u2031_.put(26, 26);
      spr_u2031_.put(27, 27);
      spr_u2031_.put(28, 28);
      spr_u2031_.put(29, 29);
      spr_u2031_.put(30, 30);
      spr_u2031_.put(31, 31);
      spr_u2031_.put(32, 32);
      spr_u2031_.put(33, 33);
      spr_u2031_.put(34, 34);
      spr_u2031_.put(35, 35);
      spr_u2031_.put(36, 36);
      spr_u2031_.put(37, 37);
      spr_u2031_.put(38, 38);
      spr_u2031_.put(39, 39);
      spr_u2031_.put(40, 40);
      spr_u2031_.put(41, 41);
      spr_u2031_.put(42, 42);
      spr_u2031_.put(43, 43);
      spr_u2031_.put(44, 44);
      spr_u2031_.put(45, 45);
      spr_u2031_.put(46, 46);
      spr_u2031_.put(47, 47);
      spr_u2031_.put(48, 48);
      spr_u2031_.put(49, 49);
      spr_u2031_.put(50, 50);
      spr_u2031_.put(51, 51);
      spr_u2031_.put(52, 52);
      spr_u2031_.put(53, 53);
      spr_u2031_.put(54, 54);
      spr_u2031_.put(55, 55);
      spr_u2031_.put(56, 56);
      spr_u2031_.put(57, 57);
      spr_u2031_.put(58, 58);
      spr_u2031_.put(59, 59);
      spr_u2031_.put(60, 60);
      spr_u2031_.put(61, 61);
      spr_u2031_.put(62, 62);
      spr_u2031_.put(63, 63);
      spr_u2031_.put(64, 64);
      spr_u2031_.put(65, 65);
      spr_u2031_.put(66, 66);
      spr_u2031_.put(67, 67);
      spr_u2031_.put(68, 68);
      spr_u2031_.put(69, 69);
      spr_u2031_.put(70, 70);
      spr_u2031_.put(71, 71);
      spr_u2031_.put(72, 72);
      spr_u2031_.put(73, 73);
      spr_u2031_.put(74, 74);
      spr_u2031_.put(75, 75);
      spr_u2031_.put(76, 76);
      spr_u2031_.put(77, 77);
      spr_u2031_.put(78, 78);
      spr_u2031_.put(79, 79);
      spr_u2031_.put(80, 80);
      spr_u2031_.put(81, 81);
      spr_u2031_.put(82, 82);
      spr_u2031_.put(83, 83);
      spr_u2031_.put(84, 84);
      spr_u2031_.put(85, 85);
      spr_u2031_.put(86, 86);
      spr_u2031_.put(87, 87);
      spr_u2031_.put(88, 88);
      spr_u2031_.put(89, 89);
      spr_u2031_.put(90, 90);
      spr_u2031_.put(91, 91);
      spr_u2031_.put(92, 92);
      spr_u2031_.put(93, 93);
      spr_u2031_.put(94, 94);
      spr_u2031_.put(95, 95);
      spr_u2031_.put(96, 96);
      spr_u2031_.put(97, 97);
      spr_u2031_.put(98, 98);
      spr_u2031_.put(99, 99);
      spr_u2031_.put(100, 100);
      spr_u2031_.put(101, 101);
      spr_u2031_.put(102, 102);
      spr_u2031_.put(103, 103);
      spr_u2031_.put(104, 104);
      spr_u2031_.put(105, 105);
      spr_u2031_.put(106, 106);
      spr_u2031_.put(107, 107);
      spr_u2031_.put(108, 108);
      spr_u2031_.put(109, 109);
      spr_u2031_.put(110, 110);
      spr_u2031_.put(111, 111);
      spr_u2031_.put(112, 112);
      spr_u2031_.put(113, 113);
      spr_u2031_.put(114, 114);
      spr_u2031_.put(115, 115);
      spr_u2031_.put(116, 116);
      spr_u2031_.put(117, 117);
      spr_u2031_.put(118, 118);
      spr_u2031_.put(119, 119);
      spr_u2031_.put(120, 120);
      spr_u2031_.put(121, 121);
      spr_u2031_.put(122, 122);
      spr_u2031_.put(123, 123);
      spr_u2031_.put(124, 124);
      spr_u2031_.put(125, 125);
      spr_u2031_.put(126, 126);
      spr_u2031_.put(127, 127);
      spr_u2031_.put(128, 196);
      spr_u2031_.put(129, 185);
      spr_u2031_.put(130, 178);
      spr_u2031_.put(131, 201);
      spr_u2031_.put(132, 179);
      spr_u2031_.put(133, 214);
      spr_u2031_.put(134, 220);
      spr_u2031_.put(135, 901);
      spr_u2031_.put(136, 224);
      spr_u2031_.put(137, 226);
      spr_u2031_.put(138, 228);
      spr_u2031_.put(139, 900);
      spr_u2031_.put(140, 168);
      spr_u2031_.put(141, 231);
      spr_u2031_.put(142, 233);
      spr_u2031_.put(143, 232);
      spr_u2031_.put(144, 234);
      spr_u2031_.put(145, 235);
      spr_u2031_.put(146, 163);
      spr_u2031_.put(147, 8482);
      spr_u2031_.put(148, 238);
      spr_u2031_.put(149, 239);
      spr_u2031_.put(150, 8226);
      spr_u2031_.put(151, 189);
      spr_u2031_.put(152, 8240);
      spr_u2031_.put(153, 244);
      spr_u2031_.put(154, 246);
      spr_u2031_.put(155, 166);
      spr_u2031_.put(156, 173);
      spr_u2031_.put(157, 249);
      spr_u2031_.put(158, 251);
      spr_u2031_.put(159, 252);
      spr_u2031_.put(160, 8224);
      spr_u2031_.put(161, 915);
      spr_u2031_.put(162, 916);
      spr_u2031_.put(163, 920);
      spr_u2031_.put(164, 923);
      spr_u2031_.put(165, 926);
      spr_u2031_.put(166, 928);
      spr_u2031_.put(167, 223);
      spr_u2031_.put(168, 174);
      spr_u2031_.put(169, 169);
      spr_u2031_.put(170, 931);
      spr_u2031_.put(171, 938);
      spr_u2031_.put(172, 167);
      spr_u2031_.put(173, 8800);
      spr_u2031_.put(174, 176);
      spr_u2031_.put(175, 903);
      spr_u2031_.put(176, 913);
      spr_u2031_.put(177, 177);
      spr_u2031_.put(178, 8804);
      spr_u2031_.put(179, 8805);
      spr_u2031_.put(180, 165);
      spr_u2031_.put(181, 914);
      spr_u2031_.put(182, 917);
      spr_u2031_.put(183, 918);
      spr_u2031_.put(184, 919);
      spr_u2031_.put(185, 921);
      spr_u2031_.put(186, 922);
      spr_u2031_.put(187, 924);
      spr_u2031_.put(188, 934);
      spr_u2031_.put(189, 939);
      spr_u2031_.put(190, 936);
      spr_u2031_.put(191, 937);
      spr_u2031_.put(192, 940);
      spr_u2031_.put(193, 925);
      spr_u2031_.put(194, 172);
      spr_u2031_.put(195, 927);
      spr_u2031_.put(196, 929);
      spr_u2031_.put(197, 8776);
      spr_u2031_.put(198, 932);
      spr_u2031_.put(199, 171);
      spr_u2031_.put(200, 187);
      spr_u2031_.put(201, 8230);
      spr_u2031_.put(202, 160);
      spr_u2031_.put(203, 933);
      spr_u2031_.put(204, 935);
      spr_u2031_.put(205, 902);
      spr_u2031_.put(206, 904);
      spr_u2031_.put(207, 339);
      spr_u2031_.put(208, 8211);
      spr_u2031_.put(209, 8213);
      spr_u2031_.put(210, 8220);
      spr_u2031_.put(211, 8221);
      spr_u2031_.put(212, 8216);
      spr_u2031_.put(213, 8217);
      spr_u2031_.put(214, 247);
      spr_u2031_.put(215, 905);
      spr_u2031_.put(216, 906);
      spr_u2031_.put(217, 908);
      spr_u2031_.put(218, 910);
      spr_u2031_.put(219, 941);
      spr_u2031_.put(220, 942);
      spr_u2031_.put(221, 943);
      spr_u2031_.put(222, 972);
      spr_u2031_.put(223, 911);
      spr_u2031_.put(224, 973);
      spr_u2031_.put(225, 945);
      spr_u2031_.put(226, 946);
      spr_u2031_.put(227, 968);
      spr_u2031_.put(228, 948);
      spr_u2031_.put(229, 949);
      spr_u2031_.put(230, 966);
      spr_u2031_.put(231, 947);
      spr_u2031_.put(232, 951);
      spr_u2031_.put(233, 953);
      spr_u2031_.put(234, 958);
      spr_u2031_.put(235, 954);
      spr_u2031_.put(236, 955);
      spr_u2031_.put(237, 956);
      spr_u2031_.put(238, 957);
      spr_u2031_.put(239, 959);
      spr_u2031_.put(240, 960);
      spr_u2031_.put(241, 974);
      spr_u2031_.put(242, 961);
      spr_u2031_.put(243, 963);
      spr_u2031_.put(244, 964);
      spr_u2031_.put(245, 952);
      spr_u2031_.put(246, 969);
      spr_u2031_.put(247, 962);
      spr_u2031_.put(248, 967);
      spr_u2031_.put(249, 965);
      spr_u2031_.put(250, 950);
      spr_u2031_.put(251, 970);
      spr_u2031_.put(252, 971);
      spr_u2031_.put(253, 912);
      spr_u2031_.put(254, 944);
      spr_u2031_.put(255, 63648);
      Iterator iterator = spr_u2031_.entrySet().iterator();

      for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
         Entry entry = (Entry)iterator.next();
         spr_u201D_.put((Integer)entry.getValue(), (Integer)entry.getKey());
      }
   }

   public sprgqda() {
      super(10006);
   }
}
