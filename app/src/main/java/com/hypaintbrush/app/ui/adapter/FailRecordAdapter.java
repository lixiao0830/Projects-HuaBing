package com.hypaintbrush.app.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.hypaintbrush.app.base.MAdapter;
import com.hypaintbrush.app.databinding.ItemFailRecordBinding;
import com.hypaintbrush.app.helper.ItemComparator;
import com.hypaintbrush.app.objectbox.FailedRecordEntity;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class FailRecordAdapter extends MAdapter<FailedRecordEntity> {
    SimpleDateFormat sdf ;


    public FailRecordAdapter(@NonNull Context context, @NonNull ItemComparator<FailedRecordEntity> itemComparator) {
        super(context, itemComparator);
    }


    @Override
    public int getItemViewType(int position) {
        return super.getItemViewType(position);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemFailRecordBinding viewBing = ItemFailRecordBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        return new MHolder(viewBing);
    }

    private final class MHolder extends ViewHolder {

        ItemFailRecordBinding viewBing;

        private MHolder(ItemFailRecordBinding viewBing) {
            super(viewBing.getRoot());
            this.viewBing = viewBing;

        }

        @Override
        public void onBindView(int position) {
            FailedRecordEntity bean = getItem(position);
            if (bean == null) return;
            if (sdf==null){
                sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
            }
            String formatTime = sdf.format(new Date(bean.getTime()));
            viewBing.tvStr.setText(bean.getTitle());
            viewBing.tvTime.setText(formatTime);
        }
    }


}
