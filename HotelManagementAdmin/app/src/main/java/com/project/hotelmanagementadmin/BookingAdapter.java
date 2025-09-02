package com.project.hotelmanagementadmin;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class BookingAdapter extends RecyclerView.Adapter<BookingAdapter.ViewHolder> {

    private List<Booking> bookingList;

    public BookingAdapter(List<Booking> bookingList) {
        this.bookingList = bookingList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_booking, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Booking booking = bookingList.get(position);
        holder.guestName.setText("Guest: " + booking.getGuestName());
        holder.checkInDate.setText("Check-in: " + booking.getCheckInDate());
        holder.checkOutDate.setText("Check-out: " + booking.getCheckOutDate());
        holder.guests.setText("Guests: " + booking.getGuests());
        holder.roomType.setText("Room: " + booking.getRoomType());
    }

    @Override
    public int getItemCount() {
        return bookingList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView guestName, checkInDate, checkOutDate, guests, roomType;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            guestName = itemView.findViewById(R.id.tvGuestName);
            checkInDate = itemView.findViewById(R.id.tvCheckInDate);
            checkOutDate = itemView.findViewById(R.id.tvCheckOutDate);
            guests = itemView.findViewById(R.id.tvGuests);
            roomType = itemView.findViewById(R.id.tvRoomType);
        }
    }
}
