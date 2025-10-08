package rachman.forniandi.testfeandroidnew.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import rachman.forniandi.testfeandroidnew.databinding.ItemDataBinding
import rachman.forniandi.testfeandroidnew.domain.UserEntity

class ListAdapter (): RecyclerView.Adapter<ListAdapter.ListHolder>(){

    private var listData= listOf<UserEntity>()


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ListHolder {
        val binding= ItemDataBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ListHolder(binding)

    }

    override fun onBindViewHolder(
        holder: ListHolder,
        position: Int
    ) {
        val userData = listData[position]
        holder.tvName.text= userData.name
        holder.tvEmail.text= userData.email
    }

    override fun getItemCount(): Int {
        return listData.size
    }

    class ListHolder (view: ItemDataBinding): RecyclerView.ViewHolder(view.root){

        val tvName= view.txtUsername
        val tvEmail = view.txtEmail

    }

    fun setData(contentData: List<UserEntity>) {
        val dataDiffUtil = ListDiffUtil(contentData, contentData)
        val diffUtilResult = DiffUtil.calculateDiff(dataDiffUtil)
        listData = contentData
        diffUtilResult.dispatchUpdatesTo(this)
    }
}