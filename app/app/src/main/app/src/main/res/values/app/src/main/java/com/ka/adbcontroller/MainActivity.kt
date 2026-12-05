
package com.ka.adbcontroller

import android.app.Activity
import android.hardware.usb.UsbDevice
import android.hardware.usb.UsbManager
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {

    private lateinit var usbManager: UsbManager
    private lateinit var status: TextView
    private lateinit var deviceList: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        usbManager = getSystemService(USB_SERVICE) as UsbManager

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 28, 22, 22)
            setBackgroundColor(Color.rgb(15, 23, 42))
        }

        val title = TextView(this).apply {
            text = "KA ADB Controller"
            textSize = 25f
            setTextColor(Color.WHITE)
        }

        status = TextView(this).apply {
            text = "Memeriksa USB..."
            textSize = 14f
            setTextColor(Color.WHITE)
            setPadding(0, 20, 0, 20)
        }

        val scan = Button(this).apply {
            text = "Pindai Perangkat USB"
            setOnClickListener { scanUsb() }
        }

        val mode = TextView(this).apply {
            text = "ADB MODE     |     FASTBOOT MODE"
            textSize = 16f
            setTextColor(Color.WHITE)
            setPadding(0, 25, 0, 20)
        }

        deviceList = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        root.addView(title)
        root.addView(status)
        root.addView(scan)
        root.addView(mode)
        root.addView(deviceList)

        setContentView(root)
        scanUsb()
    }

    private fun scanUsb() {
        deviceList.removeAllViews()

        val devices: Collection<UsbDevice> =
            usbManager.deviceList.values

        status.text = "Perangkat USB ditemukan: ${devices.size}"

        if (devices.isEmpty()) {
            showDevice("Belum ada perangkat USB terdeteksi.")
            return
        }

        devices.forEach { device ->
            showDevice(
                "Nama: ${device.deviceName}\n" +
                "Vendor ID: ${device.vendorId}\n" +
                "Product ID: ${device.productId}"
            )
        }
    }

    private fun showDevice(text: String) {
        val item = TextView(this).apply {
            this.text = text
            textSize = 14f
            setTextColor(Color.WHITE)
            setPadding(15, 20, 15, 20)
            setBackgroundColor(Color.rgb(30, 41, 59))
        }

        deviceList.addView(
            item,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )
    }
}
