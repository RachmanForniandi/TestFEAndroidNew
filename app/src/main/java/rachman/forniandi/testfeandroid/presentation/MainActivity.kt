package rachman.forniandi.testfeandroid.presentation

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import dagger.hilt.android.AndroidEntryPoint
import rachman.forniandi.testfeandroid.R
import rachman.forniandi.testfeandroid.adapters.ListAdapter
import rachman.forniandi.testfeandroid.databinding.ActivityMainBinding
import rachman.forniandi.testfeandroid.networkUtils.NetworkResponse
import kotlin.getValue

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val mainAdapter by lazy { ListAdapter(this@MainActivity) }
    private val viewModel: MainViewModel by viewModels()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListData()
        setupSwipeRefreshData()
        setupObserverData()

        //binding.swipeRefreshList.isRefreshing = true
        viewModel.getDataUsers()
    }

    private fun setupListData() {
        binding.rvList.adapter = mainAdapter

        showShimmerEffect()
    }

    private fun setupSwipeRefreshData() {
        binding.swipeRefreshList.setOnRefreshListener {
            viewModel.getDataUsers()
        }
    }

    private fun setupObserverData() {
        viewModel.users.observe(this) { response ->
            when (response) {
                is NetworkResponse.Loading -> {
                    showShimmerEffect()
                }
                is NetworkResponse.Success -> {
                    hideShimmerEffect()
                    val data = response.data

                    if (data.isNullOrEmpty()) {
                        binding.imgDataEmpty.visibility = View.VISIBLE
                        binding.txtLblDataNotAvailable.visibility = View.VISIBLE
                        binding.btnReloadPage.visibility = View.VISIBLE
                        binding.btnReloadPage.setOnClickListener {
                            viewModel.getDataUsers()
                        }
                    } else {
                        mainAdapter.setData(data)
                        binding.imgDataEmpty.visibility = View.GONE
                        binding.txtLblDataNotAvailable.visibility = View.GONE
                        binding.btnReloadPage.visibility = View.GONE
                    }

                    binding.swipeRefreshList.isRefreshing = false
                }
                is NetworkResponse.Error -> {
                    hideShimmerEffect()
                    Toast.makeText(this, response.errorMessage, Toast.LENGTH_SHORT).show()
                    Log.e("Error", response.errorMessage)
                    binding.imgDataEmpty.visibility = View.VISIBLE
                    binding.txtLblDataNotAvailable.visibility = View.VISIBLE
                    binding.btnReloadPage.visibility = View.VISIBLE
                    binding.btnReloadPage.setOnClickListener {
                        viewModel.getDataUsers()
                    }
                }

            }
        }
    }


    private fun showShimmerEffect() {
        binding.shimmerLayout.startShimmer()
        binding.shimmerLayout.visibility = View.VISIBLE
        binding.rvList.visibility = View.GONE
    }

    private fun hideShimmerEffect() {
        binding.shimmerLayout.stopShimmer()
        binding.shimmerLayout.visibility = View.GONE
        binding.rvList.visibility = View.VISIBLE
    }


}