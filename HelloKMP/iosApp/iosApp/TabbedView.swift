//
//  ContentView.swift
//  iosApp
//
//  Created by Nouman Pervez on 01/12/26.
//

import SwiftUI

struct TabbedView: View {
    var body: some View {
        TabView {
            Tab("Local", systemImage: "iphone") {
                LocalView()
            }
            Tab("Remote", systemImage: "cloud") {
                RemoteView()
            }
        }
    }
}

#Preview {
    TabbedView()
}
