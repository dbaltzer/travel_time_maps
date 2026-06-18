package main;

import java.awt.geom.Point2D;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;


import com.vividsolutions.jump.io.IllegalParametersException;

import graph.generic.DiGraph.DiGraphNode;
import graph.routing.MultiModalRouter;
import graph.routing.Router;
import graph.types.GeofabrikData;
import graph.types.IsoEdge;
import graph.types.IsoVertex;
import graph.types.RoadGraph;
import io.gtfs.GTFSCropper;
import io.shp.GeofabrikFactory;
import io.shp.ShapeFileReader;
import util.geometry.Envelope;

public class Main_Eclipse extends AbstractMain {

	public static <E_road> void main(String[] args) throws IllegalParametersException, Exception  {
		
		AbstractMain.VERBOSE = true;

		// Daten einlesen und Initialisierung
		// File roadShape = new File("data/flughafen/flughafen.shp");
		File roadShape = new File("data/road/bonnUTM.shp");
		// File gtfsDir = new File("data/gtfs_sb_mat"); //Seilbahn
		// File gtfsDir = new File("data/gtfs_vrs"); //Flughafen
		// File gtfsDir = new File("data/gtfs_westbahn"); //Westbahn
		// File gtfsDir = new File("data/gtfs_beides"); //Beides
		// File gtfsDir = new File("data/gtfs_cropped2"); //Normal Bonn#
		File gtfsDir = new File("data/gtfs_alt"); //Normal Bonn 2020
		
		// GTFS Cropper
		
		// GTFSCropper gtfs_crop = new GTFSCropper(new File("data/gtfs_roh"), new File("data/gtfs_cropped2"), new Envelope(359998.782, 5616468.923, 375020.730, 5627643.549));
		// GTFSCropper gtfs_crop = new GTFSCropper(new File("data/gtfs_roh"), new File("data/gtfs_S23"), new Envelope(358954.747, 5615553.002, 379773.977, 5634264.322));
		
		GeofabrikFactory gff = new GeofabrikFactory();
		RoadGraph<Point2D, GeofabrikData> roadGraph = ShapeFileReader.importFromSHP(roadShape, gff);
		
		MultiModalRouter<GeofabrikData, GeofabrikData> router = new MultiModalRouter<>(roadGraph, gtfsDir, Router.GEOFABRIK_FACTORY);
		
		// Startzeit und maximale Reisezeit
		router.setStarttime(36000l);
		long time = 3600l;
		
		// Startknoten
		
		//DiGraphNode<Point2D, GeofabrikData> start1 = roadGraph.getNode(58427);		
		//DiGraphNode<Point2D, GeofabrikData> start2 = roadGraph.getNode(20684);		
		//DiGraphNode<Point2D, GeofabrikData> start3 = roadGraph.getNode(24259);			
		//DiGraphNode<Point2D, GeofabrikData> start4 = roadGraph.getNode(108086);		
		//DiGraphNode<Point2D, GeofabrikData> start5 = roadGraph.getNode(72009);		
		//DiGraphNode<Point2D, GeofabrikData> start6 = roadGraph.getNode(33558);			
		//DiGraphNode<Point2D, GeofabrikData> start7 = roadGraph.getNode(100779);		
		//DiGraphNode<Point2D, GeofabrikData> start8 = roadGraph.getNode(1372);		
		//DiGraphNode<Point2D, GeofabrikData> start9 = roadGraph.getNode(62058);
		
		// IDs für Krankenhäuser als Start finden
		//DiGraphNode<Point2D, GeofabrikData> start1 = roadGraph.getNode(roadGraph.getDiGraphNode(367210.55, 5622162.85, 170.0).getId()); // Beuel
		//DiGraphNode<Point2D, GeofabrikData> start2 = roadGraph.getNode(roadGraph.getDiGraphNode(365806.07, 5621322.58, 170.0).getId()); // Südstadt
		//DiGraphNode<Point2D, GeofabrikData> start3 = roadGraph.getNode(roadGraph.getDiGraphNode(361037.54, 5619164.28, 170.0).getId()); // Medinghoven
		DiGraphNode<Point2D, GeofabrikData> start4 = roadGraph.getNode(roadGraph.getDiGraphNode(365455.42, 5620071.03, 170.0).getId()); // Poppelsdorf
		//DiGraphNode<Point2D, GeofabrikData> start5 = roadGraph.getNode(roadGraph.getDiGraphNode(365843.35, 5618470.15, 270.0).getId()); // Venusberg
		//DiGraphNode<Point2D, GeofabrikData> start6 = roadGraph.getNode(roadGraph.getDiGraphNode(368039.45, 5619513.13, 270.0).getId()); // Gronau
		//DiGraphNode<Point2D, GeofabrikData> start7 = roadGraph.getNode(roadGraph.getDiGraphNode(367714.76, 5616264.83, 270.0).getId()); // Schweinheim
		//DiGraphNode<Point2D, GeofabrikData> start8 = roadGraph.getNode(roadGraph.getDiGraphNode(365435.45, 5623252.81, 270.0).getId()); // Nordstadt
		//DiGraphNode<Point2D, GeofabrikData> start9 = roadGraph.getNode(roadGraph.getDiGraphNode(366111.98, 5621270.11, 270.0).getId()); // Südstadt 2
		
		DiGraphNode<Point2D, GeofabrikData> start10 = roadGraph.getNode(roadGraph.getDiGraphNode(365616, 5622198, 250.0).getId()); // Friedensplatz
		System.out.println(roadGraph.getDiGraphNode(365616, 5622198, 250.0).getId());
		//DiGraphNode<Point2D, GeofabrikData> start11 = roadGraph.getNode(roadGraph.getDiGraphNode(367139,5619768,50).getId()); // Un Campus
		//DiGraphNode<Point2D, GeofabrikData> start12 = roadGraph.getNode(roadGraph.getDiGraphNode(364760,5621861,150).getId()); // Karlstr
		
		//DiGraphNode<Point2D, GeofabrikData> start13 = roadGraph.getNode(roadGraph.getDiGraphNode(367700.047,5638043.547,3.0).getId()); // Flughafen
		//DiGraphNode<Point2D, GeofabrikData> start14 = roadGraph.getNode(roadGraph.getDiGraphNode(364826.90,5635819.95,3.0).getId()); // Porz-Wahn
		
		//DiGraphNode<Point2D, GeofabrikData> start15 = roadGraph.getNode(roadGraph.getDiGraphNode(365825.047, 5622340.985, 250.0).getId()); // Friedensplatz 2
		
		
		ArrayList<DiGraphNode<Point2D, GeofabrikData>> startnodes = new ArrayList<DiGraphNode<Point2D, GeofabrikData>>();
		//startnodes.add(start1);
		//startnodes.add(start2);
		//startnodes.add(start3);
		//startnodes.add(start4);
		//startnodes.add(start5);
		//startnodes.add(start6);
		//startnodes.add(start7);
		//startnodes.add(start8);
		//startnodes.add(start9);
		
		startnodes.add(start10);
		
		// eigene run-Methode ausführen um Liste mit Zeiten zu erzeugen
		
		//router.run(startnodes, time);
		
		router.run1kn(start4, time);
		
		//router.run_tagesmittel(startnodes, time);
		
		
	}
}
