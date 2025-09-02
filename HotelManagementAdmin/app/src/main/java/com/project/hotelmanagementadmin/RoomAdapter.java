package com.project.hotelmanagementadmin;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RoomAdapter extends RecyclerView.Adapter<RoomAdapter.ViewHolder> {
    private Context context;
    private List<RoomModel> roomList;

    public RoomAdapter(Context context, List<RoomModel> roomList) {
        this.context = context;
        this.roomList = roomList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_room, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        RoomModel room = roomList.get(position);
        holder.roomType.setText("Type: " + room.getRoomType());
        holder.roomStatus.setText("Status: " + room.getRoomStatus());
        holder.roomNumber.setText("Room #: " + room.getRoomNumber());
        holder.roomPrice.setText("Price: $" + room.getRoomPrice());
    }

    @Override
    public int getItemCount() {
        return roomList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView roomType, roomStatus, roomNumber, roomPrice;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            roomType = itemView.findViewById(R.id.textRoomType);
            roomStatus = itemView.findViewById(R.id.tvRoomAvailability);
            roomNumber = itemView.findViewById(R.id.tvRoomNumber);
            roomPrice = itemView.findViewById(R.id.tvRoomPrice); // Ensure this TextView exists in XML
        }
    }
}
