//
//  ContentView.swift
//  iosApp
//
//  Created by Nouman Pervez on 01/12/26.
//

import SwiftUI
import Shared

struct ContentView: View {
    
    @State var name: String = ""
    @State var count: Int32 = 0
    private let counter = Counter()
    
    var body: some View {
        VStack(alignment: .leading, spacing: 32) {
            TextField("Your name", text: $name)
                .foregroundStyle(.red)
            Text(Greeting().greet(name: name))
                .font(.system(size: 19))
                .foregroundStyle(.green)
            Button("Tapped \(count) times") {
                count = counter.increment()
            }
            .buttonStyle(.borderedProminent)
        }
        .padding(35)
    }
}

#Preview {
    ContentView()
}
