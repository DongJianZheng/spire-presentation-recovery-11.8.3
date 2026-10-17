package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class spriuca extends sprkxca {
   public static HashMap<Integer, Integer> spr_u201D_ = new HashMap<>();
   public static HashMap<Integer, Integer> spr_u2031_ = new HashMap<>();

   @Override
   public char spr_u252E__u215B_/* $VF was: spr┮⅛ */(byte i) {
      return (char)spr_u201D_.get(i & 0xFF).intValue();
   }

   @Override
   public byte spr_u2444__u215C_/* $VF was: spr⑄⅜ */(char i) {
      if (spr_u2031_.containsKey(i)) {
         return spr_u2031_.get(i).byteValue();
      }

      short short3;
      switch (i) {
         case 167:
            short3 = 21;


            int b33 = 21;
            break;
         case 182:
            byte b32;
            short3 = b32 = 20;
            break;
         case 914:
            short short2;
            short3 = short2 = 144;
            break;
         case 934:
            short short1;
            short3 = short1 = 146;
            break;
         case 1642:
            byte b31;
            short3 = b31 = 37;
            break;
         case 8252:
            byte b30;
            short3 = b30 = 19;
            break;
         case 8592:
            byte b29;
            short3 = b29 = 27;
            break;
         case 8593:
            byte b28;
            short3 = b28 = 24;
            break;
         case 8594:
            byte b27;
            short3 = b27 = 26;
            break;
         case 8595:
            byte b26;
            short3 = b26 = 25;
            break;
         case 8596:
            byte b25;
            short3 = b25 = 29;
            break;
         case 8597:
            byte b24;
            short3 = b24 = 18;
            break;
         case 8616:
            byte b23;
            short3 = b23 = 23;
            break;
         case 8735:
            byte b22;
            short3 = b22 = 28;
            break;
         case 8962:
            byte b21;
            short3 = b21 = 127;
            break;
         case 9552:
            byte b20;
            short3 = b20 = 5;
            break;
         case 9553:
            byte b19;
            short3 = b19 = 6;
            break;
         case 9556:
            byte b18;
            short3 = b18 = 13;
            break;
         case 9559:
            byte b17;
            short3 = b17 = 12;
            break;
         case 9562:
            byte b16;
            short3 = b16 = 14;
            break;
         case 9565:
            byte b15;
            short3 = b15 = 15;
            break;
         case 9568:
            byte b14;
            short3 = b14 = 10;
            break;
         case 9571:
            byte b13;
            short3 = b13 = 8;
            break;
         case 9574:
            byte b12;
            short3 = b12 = 9;
            break;
         case 9577:
            byte b11;
            short3 = b11 = 11;
            break;
         case 9580:
            byte b10;
            short3 = b10 = 7;
            break;
         case 9644:
            byte b9;
            short3 = b9 = 22;
            break;
         case 9650:
            byte b8;
            short3 = b8 = 30;
            break;
         case 9658:
            byte b7;
            short3 = b7 = 16;
            break;
         case 9660:
            byte b6;
            short3 = b6 = 31;
            break;
         case 9668:
            byte b5;
            short3 = b5 = 17;
            break;
         case 9786:
            byte b4;
            short3 = b4 = 1;
            break;
         case 9788:
            byte b3;
            short3 = b3 = 4;
            break;
         case 9834:
            byte b2;
            short3 = b2 = 2;
            break;
         case 9835:
            byte b1;
            short3 = b1 = 3;
            break;
         default:
            byte b0;
            short3 = b0 = 63;
      }

      return (byte)short3;
   }

   static {
      spr_u201D_.put(0, 0);
      spr_u201D_.put(1, 1);
      spr_u201D_.put(2, 2);
      spr_u201D_.put(3, 3);
      spr_u201D_.put(4, 4);
      spr_u201D_.put(5, 5);
      spr_u201D_.put(6, 6);
      spr_u201D_.put(7, 7);
      spr_u201D_.put(8, 8);
      spr_u201D_.put(9, 9);
      spr_u201D_.put(10, 10);
      spr_u201D_.put(11, 11);
      spr_u201D_.put(12, 12);
      spr_u201D_.put(13, 13);
      spr_u201D_.put(14, 14);
      spr_u201D_.put(15, 15);
      spr_u201D_.put(16, 16);
      spr_u201D_.put(17, 17);
      spr_u201D_.put(18, 18);
      spr_u201D_.put(19, 19);
      spr_u201D_.put(20, 20);
      spr_u201D_.put(21, 21);
      spr_u201D_.put(22, 22);
      spr_u201D_.put(23, 23);
      spr_u201D_.put(24, 24);
      spr_u201D_.put(25, 25);
      spr_u201D_.put(26, 26);
      spr_u201D_.put(27, 27);
      spr_u201D_.put(28, 28);
      spr_u201D_.put(29, 29);
      spr_u201D_.put(30, 30);
      spr_u201D_.put(31, 31);
      spr_u201D_.put(32, 32);
      spr_u201D_.put(33, 33);
      spr_u201D_.put(34, 34);
      spr_u201D_.put(35, 35);
      spr_u201D_.put(36, 36);
      spr_u201D_.put(37, 37);
      spr_u201D_.put(38, 38);
      spr_u201D_.put(39, 39);
      spr_u201D_.put(40, 40);
      spr_u201D_.put(41, 41);
      spr_u201D_.put(42, 42);
      spr_u201D_.put(43, 43);
      spr_u201D_.put(44, 44);
      spr_u201D_.put(45, 45);
      spr_u201D_.put(46, 46);
      spr_u201D_.put(47, 47);
      spr_u201D_.put(48, 48);
      spr_u201D_.put(49, 49);
      spr_u201D_.put(50, 50);
      spr_u201D_.put(51, 51);
      spr_u201D_.put(52, 52);
      spr_u201D_.put(53, 53);
      spr_u201D_.put(54, 54);
      spr_u201D_.put(55, 55);
      spr_u201D_.put(56, 56);
      spr_u201D_.put(57, 57);
      spr_u201D_.put(58, 58);
      spr_u201D_.put(59, 59);
      spr_u201D_.put(60, 60);
      spr_u201D_.put(61, 61);
      spr_u201D_.put(62, 62);
      spr_u201D_.put(63, 63);
      spr_u201D_.put(64, 64);
      spr_u201D_.put(65, 65);
      spr_u201D_.put(66, 66);
      spr_u201D_.put(67, 67);
      spr_u201D_.put(68, 68);
      spr_u201D_.put(69, 69);
      spr_u201D_.put(70, 70);
      spr_u201D_.put(71, 71);
      spr_u201D_.put(72, 72);
      spr_u201D_.put(73, 73);
      spr_u201D_.put(74, 74);
      spr_u201D_.put(75, 75);
      spr_u201D_.put(76, 76);
      spr_u201D_.put(77, 77);
      spr_u201D_.put(78, 78);
      spr_u201D_.put(79, 79);
      spr_u201D_.put(80, 80);
      spr_u201D_.put(81, 81);
      spr_u201D_.put(82, 82);
      spr_u201D_.put(83, 83);
      spr_u201D_.put(84, 84);
      spr_u201D_.put(85, 85);
      spr_u201D_.put(86, 86);
      spr_u201D_.put(87, 87);
      spr_u201D_.put(88, 88);
      spr_u201D_.put(89, 89);
      spr_u201D_.put(90, 90);
      spr_u201D_.put(91, 91);
      spr_u201D_.put(92, 92);
      spr_u201D_.put(93, 93);
      spr_u201D_.put(94, 94);
      spr_u201D_.put(95, 95);
      spr_u201D_.put(96, 96);
      spr_u201D_.put(97, 97);
      spr_u201D_.put(98, 98);
      spr_u201D_.put(99, 99);
      spr_u201D_.put(100, 100);
      spr_u201D_.put(101, 101);
      spr_u201D_.put(102, 102);
      spr_u201D_.put(103, 103);
      spr_u201D_.put(104, 104);
      spr_u201D_.put(105, 105);
      spr_u201D_.put(106, 106);
      spr_u201D_.put(107, 107);
      spr_u201D_.put(108, 108);
      spr_u201D_.put(109, 109);
      spr_u201D_.put(110, 110);
      spr_u201D_.put(111, 111);
      spr_u201D_.put(112, 112);
      spr_u201D_.put(113, 113);
      spr_u201D_.put(114, 114);
      spr_u201D_.put(115, 115);
      spr_u201D_.put(116, 116);
      spr_u201D_.put(117, 117);
      spr_u201D_.put(118, 118);
      spr_u201D_.put(119, 119);
      spr_u201D_.put(120, 120);
      spr_u201D_.put(121, 121);
      spr_u201D_.put(122, 122);
      spr_u201D_.put(123, 123);
      spr_u201D_.put(124, 124);
      spr_u201D_.put(125, 125);
      spr_u201D_.put(126, 126);
      spr_u201D_.put(127, 127);
      spr_u201D_.put(128, 176);
      spr_u201D_.put(129, 183);
      spr_u201D_.put(130, 8729);
      spr_u201D_.put(131, 8730);
      spr_u201D_.put(132, 9618);
      spr_u201D_.put(133, 9472);
      spr_u201D_.put(134, 9474);
      spr_u201D_.put(135, 9532);
      spr_u201D_.put(136, 9508);
      spr_u201D_.put(137, 9516);
      spr_u201D_.put(138, 9500);
      spr_u201D_.put(139, 9524);
      spr_u201D_.put(140, 9488);
      spr_u201D_.put(141, 9484);
      spr_u201D_.put(142, 9492);
      spr_u201D_.put(143, 9496);
      spr_u201D_.put(144, 946);
      spr_u201D_.put(145, 8734);
      spr_u201D_.put(146, 966);
      spr_u201D_.put(147, 177);
      spr_u201D_.put(148, 189);
      spr_u201D_.put(149, 188);
      spr_u201D_.put(150, 8776);
      spr_u201D_.put(151, 171);
      spr_u201D_.put(152, 187);
      spr_u201D_.put(153, 65271);
      spr_u201D_.put(154, 65272);
      spr_u201D_.put(155, 155);
      spr_u201D_.put(156, 156);
      spr_u201D_.put(157, 65275);
      spr_u201D_.put(158, 65276);
      spr_u201D_.put(159, 159);
      spr_u201D_.put(160, 160);
      spr_u201D_.put(161, 173);
      spr_u201D_.put(162, 65154);
      spr_u201D_.put(163, 163);
      spr_u201D_.put(164, 164);
      spr_u201D_.put(165, 65156);
      spr_u201D_.put(166, 63678);
      spr_u201D_.put(167, 63679);
      spr_u201D_.put(168, 65166);
      spr_u201D_.put(169, 65167);
      spr_u201D_.put(170, 65173);
      spr_u201D_.put(171, 65177);
      spr_u201D_.put(172, 1548);
      spr_u201D_.put(173, 65181);
      spr_u201D_.put(174, 65185);
      spr_u201D_.put(175, 65189);
      spr_u201D_.put(176, 1632);
      spr_u201D_.put(177, 1633);
      spr_u201D_.put(178, 1634);
      spr_u201D_.put(179, 1635);
      spr_u201D_.put(180, 1636);
      spr_u201D_.put(181, 1637);
      spr_u201D_.put(182, 1638);
      spr_u201D_.put(183, 1639);
      spr_u201D_.put(184, 1640);
      spr_u201D_.put(185, 1641);
      spr_u201D_.put(186, 65233);
      spr_u201D_.put(187, 1563);
      spr_u201D_.put(188, 65201);
      spr_u201D_.put(189, 65205);
      spr_u201D_.put(190, 65209);
      spr_u201D_.put(191, 1567);
      spr_u201D_.put(192, 162);
      spr_u201D_.put(193, 65152);
      spr_u201D_.put(194, 65153);
      spr_u201D_.put(195, 65155);
      spr_u201D_.put(196, 65157);
      spr_u201D_.put(197, 65226);
      spr_u201D_.put(198, 65163);
      spr_u201D_.put(199, 65165);
      spr_u201D_.put(200, 65169);
      spr_u201D_.put(201, 65171);
      spr_u201D_.put(202, 65175);
      spr_u201D_.put(203, 65179);
      spr_u201D_.put(204, 65183);
      spr_u201D_.put(205, 65187);
      spr_u201D_.put(206, 65191);
      spr_u201D_.put(207, 65193);
      spr_u201D_.put(208, 65195);
      spr_u201D_.put(209, 65197);
      spr_u201D_.put(210, 65199);
      spr_u201D_.put(211, 65203);
      spr_u201D_.put(212, 65207);
      spr_u201D_.put(213, 65211);
      spr_u201D_.put(214, 65215);
      spr_u201D_.put(215, 65217);
      spr_u201D_.put(216, 65221);
      spr_u201D_.put(217, 65227);
      spr_u201D_.put(218, 65231);
      spr_u201D_.put(219, 166);
      spr_u201D_.put(220, 172);
      spr_u201D_.put(221, 247);
      spr_u201D_.put(222, 215);
      spr_u201D_.put(223, 65225);
      spr_u201D_.put(224, 1600);
      spr_u201D_.put(225, 65235);
      spr_u201D_.put(226, 65239);
      spr_u201D_.put(227, 65243);
      spr_u201D_.put(228, 65247);
      spr_u201D_.put(229, 65251);
      spr_u201D_.put(230, 65255);
      spr_u201D_.put(231, 65259);
      spr_u201D_.put(232, 65261);
      spr_u201D_.put(233, 65263);
      spr_u201D_.put(234, 65267);
      spr_u201D_.put(235, 65213);
      spr_u201D_.put(236, 65228);
      spr_u201D_.put(237, 65230);
      spr_u201D_.put(238, 65229);
      spr_u201D_.put(239, 65249);
      spr_u201D_.put(240, 65149);
      spr_u201D_.put(241, 1617);
      spr_u201D_.put(242, 65253);
      spr_u201D_.put(243, 65257);
      spr_u201D_.put(244, 65260);
      spr_u201D_.put(245, 65264);
      spr_u201D_.put(246, 65266);
      spr_u201D_.put(247, 65232);
      spr_u201D_.put(248, 65237);
      spr_u201D_.put(249, 65269);
      spr_u201D_.put(250, 65270);
      spr_u201D_.put(251, 65245);
      spr_u201D_.put(252, 65241);
      spr_u201D_.put(253, 65265);
      spr_u201D_.put(254, 9632);
      spr_u201D_.put(255, 63680);
      Iterator iterator = spr_u201D_.entrySet().iterator();

      for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
         Entry entry = (Entry)iterator.next();
         spr_u2031_.put((Integer)entry.getValue(), (Integer)entry.getKey());
      }
   }

   public spriuca() {
      super(864);
   }
}
